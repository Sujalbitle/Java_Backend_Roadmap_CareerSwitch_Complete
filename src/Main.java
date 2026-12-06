import strings.DefiningString;
import strings.UsingStringLiterals;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main() {
    DefiningString d=new DefiningString();
    System.out.println(d.getName());
    UsingStringLiterals s=new UsingStringLiterals();
    System.out.println(s.getString());
}
