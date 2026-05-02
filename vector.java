public class vector {
    private String[] vectorArray;//масив у якому зберігаються елементи
    public int size = 0;//кількість елементів

    public vector() {
        vectorArray = new String[10];//масив на 10 елементів
    }

    public void addElementFromEnd(String element) {//додавання в кінець
        if (size == vectorArray.length) {
            grow();//якщо масив заповнений - збільшувати його
        }
        vectorArray[size] = element;//запис елементу на перше вілье місце
        size++;//збільшення кількості елементів
    }

    private void grow() {//приватна функція яка використовується лише всередні класу
        int newCapacity = vectorArray.length * 2;//створення новго розміру у два рази більше
        String[] newArray = new String[newCapacity];//створення більшого масиву

        System.arraycopy(vectorArray, 0, newArray, 0, vectorArray.length);//копіювання всіх старих елементів у новий

        vectorArray = newArray;//новий масив
    }

    public void addElementToIndex(int index, String element) {//додаваннч за індексом
        if (index < 0 || index > size) {//індекс не може бути меньшим за 0 або більшим за кількість елементів
            throw new IndexOutOfBoundsException("Індекс " + index + "Розмір " + size);//виключення за для уникнення помилки
        }

        if (size == vectorArray.length) {
            grow();//якщо місця немає - збільшуємо масив
        }

        System.arraycopy(vectorArray, index, vectorArray, index + 1, size - index);//зсування елементів вправо

        vectorArray[index] = element;//вставлення нового елементу
        size++;//збільшення кількості елементів
    }

    public void deleteElementToIndex(int index) {//видалення за індексом
        if (index < 0 || index >= size) {//індекс не може бути меньшим за 0 або більшим за кількість елементів
            throw new IndexOutOfBoundsException("Індекс " + index + " Розмір " + size);
        }
        int numMoved = size - index - 1;//перевірка скільки елементів треба зсунути вже наліво

        if (numMoved > 0) {
            System.arraycopy(vectorArray, index + 1, vectorArray, index, numMoved);
        }//зсунення і вставлення

        vectorArray[size - 1] = null;
        size--;//прибираємо останній елемент і зменшуємо кількість елементів
    }

    public void deleteElementFromEnd() {//видалення з кінця
        if (size == 0) {
            throw new IllegalArgumentException("Пустий масив");//якщо розмір = 0 - пустий масив
        }
        vectorArray[size - 1] = null;//видалення останього елементу
        size--;
    }

    public String getElement(int index) {//отримання останього елементу
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс " + index);
        }
        return vectorArray[index];//повернення елементу
    }

    public int getSize() {
        return size;
    }

    public int getElementsBuffer() {
        return vectorArray.length;
    }

    public String getElements() {
        if (size == 0) {
            return "[]";
        }

        String result = "[";//початок форматьування рядка з квадратних дужок

        for (int i = 0; i < size; i++) {
            result += vectorArray[i];//додавання кожного елементу

            if (i != size - 1) {//без коми в кінці як при звичайному показі
                result += ", ";
            }
        }

        result += "]";//закриття списку
        return
                result;
    }
}