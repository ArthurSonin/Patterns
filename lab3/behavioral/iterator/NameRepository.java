package behavioral.iterator;

public class NameRepository implements Container {
    public String[] names = {"Олександр", "Марія", "Дмитро", "Анна"};

    @Override
    public Iterator getIterator() {
        return new NameIterator();
    }

    // Внутрішній клас-ітератор, який знає, як обходити масив names
    private class NameIterator implements Iterator {
        int index;

        @Override
        public boolean hasNext() {
            return index < names.length;
        }

        @Override
        public Object next() {
            if (this.hasNext()) {
                return names[index++];
            }
            return null;
        }
    }
}