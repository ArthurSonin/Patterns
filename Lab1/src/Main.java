import creational.abstract_factory.Furniture;
import creational.abstract_factory.FurnitureFactory;
import creational.abstract_factory.FurnitureType;
import creational.builder.BurgerBuilder;
import creational.factory.ButtonFactory;
import creational.factory.ButtonType;
import creational.factory_method.DocumentGenerator;
import creational.factory_method.DocumentType;
import creational.factory_method.PdfGenerator;
import creational.factory_method.TxtGenerator;
import creational.prototype.Burber;
import creational.singleton.Hospital;

public class Main {

    public static void main(String[] args) {
        System.out.println("----------Abstract factory begin---------");
        FurnitureFactory furniturefactory = Furniture.FactoryMaker.makeFactory(FurnitureType.WOODEN);
        var WoodenSet = new Furniture(
                furniturefactory.createChair(),
                furniturefactory.createTable()
        );
        System.out.println(WoodenSet.chair().description());
        System.out.println(WoodenSet.table().description());
        furniturefactory = Furniture.FactoryMaker.makeFactory(FurnitureType.STONE);
        var StoneSet = new Furniture(
                furniturefactory.createChair(),
                furniturefactory.createTable()
        );
        System.out.println(StoneSet.chair().description());
        System.out.println(StoneSet.table().description());
        furniturefactory = Furniture.FactoryMaker.makeFactory(FurnitureType.GOLD);
        var GoldSet = new Furniture(
                furniturefactory.createChair(),
                furniturefactory.createTable()
        );
        System.out.println(GoldSet.chair().description());
        System.out.println(GoldSet.table().description());
        System.out.println("-----------Abstract factory end----------");
        System.out.println();

        System.out.println("----------Builder begin---------");
        var burger1 = new BurgerBuilder.Builder("Big Mac")
                .setBun(creational.builder.Bun.SESAME)
                .setCutlet(creational.builder.Cutlet.BEEF)
                .setDegreeOfRoasting(creational.builder.Degree_of_roasting.MEDIUM)
                .setCheese(creational.builder.Cheese.CHEDDAR)
                .setSauces(creational.builder.Sauces.KETCHUP)
                .build();
        System.out.println(burger1.toString());
        var burger2 = new BurgerBuilder.Builder("Cheeseburger")
                .setBun(creational.builder.Bun.WHEAT)
                .setCutlet(creational.builder.Cutlet.CHICKEN)
                .setDegreeOfRoasting(creational.builder.Degree_of_roasting.WELL_DONE)
                .setCheese(creational.builder.Cheese.WITHOUT)
                .setSauces(creational.builder.Sauces.MAYONNAISE)
                .build();
        System.out.println(burger2.toString());
        System.out.println("----------Builder end----------");

        System.out.println("----------Factory start----------");
        System.out.println("Button factory begin to work.");
        var radioButton = ButtonFactory.createButton(ButtonType.RADIO);
        var textButton = ButtonFactory.createButton(ButtonType.TEXT);
        var iconButton = ButtonFactory.createButton(ButtonType.ICON);
        System.out.println(radioButton.getDescription());
        System.out.println(textButton.getDescription());
        System.out.println(iconButton.getDescription());
        System.out.println("----------Factory end----------");
        System.out.println();

        System.out.println("----------Factory method begin----------");
        DocumentGenerator Generator = new PdfGenerator();
        creational.factory_method.Document document 
        = Generator.createdocument(DocumentType.PDF);
        System.out.println(Generator + " created " + document);
        Generator = new TxtGenerator();
        document = Generator.createdocument(DocumentType.TXT);
        System.out.println(Generator + " created " + document);
        System.out.println("----------Factory method end----------");
        System.out.println();

        System.out.println("----------Prototype begin----------");
        Burber burber = new Burber("John", 30);
        Burber clonedBurber = (Burber) burber.doClone();
        if (burber != clonedBurber) {
                System.out.println("Objects are different.");
                if (burber.equals(clonedBurber)) {
                        System.out.println("Objects are equal in content.");
                }
        }
        System.out.println("----------Prototype end----------");
        System.out.println();

        System.out.println("----------Singleton begin----------");
        Hospital hospital = Hospital.getInstance();
        System.out.println(hospital.hashCode());
        System.out.println(hospital.doctor());
        Hospital hospital1 = Hospital.getInstance();
        System.out.println(hospital1.hashCode());
        System.out.println(hospital1.doctor());
        System.out.println("----------Singleton end----------");
        System.out.println();

    }
}
