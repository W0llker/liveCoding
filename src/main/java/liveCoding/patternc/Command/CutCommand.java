package liveCoding.patternc.Command;

public class CutCommand extends Command {
    public CutCommand(Editor editor) {
        super(editor);
    }

    @Override
    public boolean execute() {
        if(editor.textField.getText().isEmpty())
            return false;

        backup();
        String source = editor.textField.getText();
        editor.clipboard = editor.textField.getSelectedText();
        editor.textField.setText(cutString(source));
        return true;
    }

    private String cutString(String text) {
        String start = text.substring(0, editor.textField.getSelectionStart());
        String end = text.substring(editor.textField.getSelectionEnd());
        return start + end;
    }
}
