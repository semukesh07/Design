package org.example.CREATIONALPATTERNS;

//Create two product interfaces: Button with render(), and Checkbox with render().
//Create the concrete products for each family: LightButton, LightCheckbox, DarkButton, DarkCheckbox. Each render() prints its own message, for example "Rendering light button".
//Create an abstract factory interface ThemeFactory with createButton() and createCheckbox().
//Create two concrete factories: LightThemeFactory and DarkThemeFactory.
//Create a client class Screen that takes a ThemeFactory through its constructor, builds its components from it, and has a render() method that renders them. Screen must not mention any Light... or Dark... class.
//In main, build one Screen with the light factory and one with the dark factory, and render both.


interface Button{
    void render();
}

interface CheckBox{
    void render();
}

class LightButton implements Button{

    @Override
    public void render() {
        System.out.println("Rendering Light Button...");
    }
}

class LightCheckBox implements CheckBox{

    @Override
    public void render() {
        System.out.println("Rendering Light checkbox...");
    }
}

class DarkButton implements Button{

    @Override
    public void render() {
        System.out.println("Rendering Dark Button...");
    }
}

class DarkCheckBox implements CheckBox{

    @Override
    public void render() {
        System.out.println("Rendering Dark checkbox...");
    }
}



interface ThemeFactory{
    Button getButton();
    CheckBox getCheckBox();
}

class LightThemeFactory implements ThemeFactory{

    @Override
    public Button getButton() {
        return new LightButton();
    }

    @Override
    public CheckBox getCheckBox() {
        return new LightCheckBox();
    }
}

class DrakThemeFactory implements ThemeFactory{

    @Override
    public Button getButton() {
        return new DarkButton();
    }

    @Override
    public CheckBox getCheckBox() {
        return new DarkCheckBox();
    }
}


class ThemeService{

    ThemeFactory factory;
    Button button;
    CheckBox checkBox;

    ThemeService(ThemeFactory factory){
        this.factory = factory;
        this.button = factory.getButton();
        this.checkBox = factory.getCheckBox();
    }

    public void displayMessage(){
        button.render();
        checkBox.render();
    }

}

public class AbstractFactory {

    static void main(String[] args){

        LightThemeFactory lightTheme = new LightThemeFactory();
        ThemeService theme1 = new ThemeService(lightTheme);
        theme1.displayMessage();

        System.out.println("---------------------------------------------");

        DrakThemeFactory darkTheme = new DrakThemeFactory();
        ThemeService theme2 = new ThemeService(darkTheme);
        theme2.displayMessage();
    }
}
