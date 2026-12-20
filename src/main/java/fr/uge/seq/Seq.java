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
/*je fais juste un test*/
/*je refais un  testttt*/
public interface Seq<E> extends Iterable<E> {
  int size();

  E get(int index);

  <R> Seq<R> map(Function<? super E, ? extends R> function);

  Optional<E> findFirst();

  Stream<E> stream();
  int a;
  @Override
  Iterator<E> iterator();

  private static <T, E> Seq<E> createSeq(List<T> elements, Function<? super T, ? extends E> mapper) {
    return new Seq<>() {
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
        return createSeq(elements, mapper.andThen(function));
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
            return index < size();
          }

          @Override
          public E next() {
            if (!hasNext()) {
              throw new NoSuchElementException();
            }
            return get(index++);
          }
        };
      }
    };
  }

  static <E> Seq<E> from(List<? extends E> list) {
    Objects.requireNonNull(list);
    return createSeq(List.copyOf(list), Function.identity());
  }

  @SafeVarargs
  static <E> Seq<E> of(E... elements) {
    Objects.requireNonNull(elements);
    return createSeq(List.of(elements), Function.identity());
  }
}