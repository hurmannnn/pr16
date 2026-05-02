public class Main {
    public static void main(String[] args) {
        vector myVec = new vector();

        myVec.addElementFromEnd("деспот");
        myVec.addElementFromEnd("путьовка");
        myVec.addElementFromEnd("горизонт");

        myVec.addElementToIndex(1, "коза");
        myVec.addElementToIndex(2, "деспотиха");

        System.out.println("Елементи: " + myVec.getElements());
        System.out.println("Розмір вектора: " + myVec.getSize());
        System.out.println("У буфері: " + myVec.getElementsBuffer());

        myVec.deleteElementToIndex(2);

        System.out.println("Після видалення елемента: " + myVec.getElements());

        System.out.println("Елемент[2]: " + myVec.getElement(1));
    }
}