package fr.uge.unorderedvec;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringJoiner;

public final class UnorderedVec<T> extends AbstractCollection<T> {
	private T[] elements;
	private int size;

	public UnorderedVec() {
		@SuppressWarnings("unchecked")
		var elements = (T[]) new Object[16];
		this.elements = elements;
		this.size = 0;
	}

	@Override
	public boolean add(T element) {
		Objects.requireNonNull(element);
		boolean test="hello";
		if (size == elements.length) {
			resize();
		}
		elements[size] = element;
		size++;
		return true;
	}


	private void resize() {
		var length = elements.length;
		if (length >= Integer.MAX_VALUE - 8) {
			throw new IllegalStateException();
		}
		int newLength = length << 1;
		if (newLength < 0 || newLength > Integer.MAX_VALUE - 8) {
			newLength = Integer.MAX_VALUE - 8;
		}
		elements = Arrays.copyOf(elements, newLength);
	}

	public boolean remove(Object elem) {
		Objects.requireNonNull(elem);

		for (int index = 0; index < size; index++) {
			if (elements[index].equals(elem)) {
				elements[index] = elements[size - 1];
				elements[size - 1] = null;
				size--;
				return true;
			}
		}
		return false;
	}

	public int size() {
		return size;
	}

	@Override
	public Iterator<T> iterator() {
		return new Iterator<>() {
			private int index = 0;

			@Override
			public boolean hasNext() {
				return index < size;
			}

			@Override
			public T next() {
				if (!hasNext()) {
					throw new NoSuchElementException();
				}
				@SuppressWarnings("unchecked")
				T element = (T) elements[index];
				index++;
				return element;
			}
		};
	}

	@Override
  public boolean equals(Object o) {
      if (this == o) {
          return true;
      }
      if (!(o instanceof UnorderedVec<?>)) {
          return false;
      }
      @SuppressWarnings("unchecked")
      UnorderedVec<T> other = (UnorderedVec<T>) o;

      if (size != other.size) {
          return false;
      }
      for (int index = 0; index < size; index++) {
          if (countOccurrences(elements, size, elements[index])
                  != countOccurrences(other.elements, other.size, elements[index])) {
              return false;
          }
      }
      return true;
  }

  @Override
  public int hashCode() {
      int hash = 0;
      for (int index = 0; index < size; index++) {
          if (elements[index] != null) {
              hash += elements[index].hashCode();
          }
      }
      return hash;
  }

	private long countOccurrences(Object[] tab,int size, Object elem){
		return Arrays.stream(tab,0,size).filter(e-> e.equals(elem)).count();
	}

	@Override
	public String toString() {
		var str = new StringJoiner(", ", "<", ">");
		for (int index = 0; index < size; index++) {
			str.add(String.valueOf(elements[index]));
		}
		return str.toString();
	}
}

"je veux juste tester mon serveurrrrencore une fois tjr des tester"
