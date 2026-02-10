package PageObject;

public enum Menu {
    Exhaustion_of_Rights("מיצוי זכויות"),
    Allowances_and_Benefits("קצבאות והטבות"),
    Insurance_Contributions("דמי ביטוח"),
    Contact_Us("צור קשר");

    private String menuItem;

    Menu(String menuItem) {
        this.menuItem = menuItem;
    }

    public String getMenuItem() {
        return this.menuItem;
    }

}
