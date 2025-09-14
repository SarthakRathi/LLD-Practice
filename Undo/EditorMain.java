public class EditorMain {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CareTaker caretaker = new CareTaker();

        editor.write("Hello World");
        caretaker.saveState(editor);
        editor.write("Hello Sarthak");
        caretaker.saveState(editor);

        System.out.println(editor.getContent());
        caretaker.undo(editor);
        System.out.println(editor.getContent());
    }
}
