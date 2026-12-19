package fr.uge.seq;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

final class SeqImpl<T, E> implements Seq<E> {
  private final List<T> elements;
  private final Function<? super T, ? extends E> mapper;

  SeqImpl(List<T> elements, Function<? super T, ? extends E> mapper) {
    this.elements = Objects.requireNonNull(elements);
    this.mapper = Objects.requireNonNull(mapper);
    super();
  }

  @Override
  public int size() {
    return elements.size();
  }

  @Override
  public E get(int index) {
    Objects.checkIndex(index, elements.size());
    return mapper.apply(elements.get(index));
  }

  @Override
  public String toString() {
    return elements.stream()
        .map(elem -> String.valueOf(mapper.apply(elem)))
        .collect(Collectors.joining(", ", "<", ">"));
  }

  @Override
  public <R> Seq<R> map(Function<? super E, ? extends R> function) {
    Objects.requireNonNull(function);
    var composed = mapper.andThen(function);
    return new SeqImpl<>(elements, composed);
  }

  @Override
  public Optional<E> findFirst() {
    return elements.stream().findFirst().map(mapper);
  }

  private Spliterator<E> spliterator(int start, int end) {
    return new Spliterator<>() {
      private int index = start;

      @Override
      public boolean tryAdvance(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        if (index < end) {
          action.accept(mapper.apply(elements.get(index++)));
          return true;
        }
        return false;
      }

      @Override
      public Spliterator<E> trySplit() {
        int middle = (index + end) >>> 1;
        if (middle <= index) {
          return null;
        }
        int oldIndex = index;
        index = middle;
        return spliterator(oldIndex, middle);
      }

      @Override
      public long estimateSize() {
        return (long) end - index;
      }

      @Override
      public int characteristics() {
        return ORDERED | IMMUTABLE | SIZED | SUBSIZED;
      }
    };
  }

  @Override
  public Stream<E> stream() {
    return StreamSupport.stream(spliterator(0, size()), false);
  }

  @Override
  public Iterator<E> iterator() {
	return new Iterator<>() {
		private int index = 0;

		@Override
		public boolean hasNext() {
			return index<size();
		}

		@Override
		public E next() {
			if(!hasNext()) {
				throw new NoSuchElementException();
			}
			return get(index++);
		}
		
		
	};
  }
}