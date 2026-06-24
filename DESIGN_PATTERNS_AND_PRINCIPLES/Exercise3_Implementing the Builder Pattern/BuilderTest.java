
public class BuilderTest {

    public static void main(String[] args) {

        Computer basicPC
                = new Computer.Builder()
                        .setCPU("Intel i3")
                        .setRAM(8)
                        .setStorage(256)
                        .build();

        Computer gamingPC
                = new Computer.Builder()
                        .setCPU("Intel i9")
                        .setRAM(32)
                        .setStorage(1024)
                        .setGraphicsCard("RTX 4080")
                        .setOperatingSystem("Windows 11")
                        .build();

        Computer officePC
                = new Computer.Builder()
                        .setCPU("AMD Ryzen 5")
                        .setRAM(16)
                        .setStorage(512)
                        .setOperatingSystem("Ubuntu")
                        .build();

        System.out.println("Basic Computer");

        basicPC.display();

        System.out.println("Gaming Computer");

        gamingPC.display();

        System.out.println("Office Computer");

        officePC.display();

    }

}
