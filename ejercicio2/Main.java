
package ulima.ejercicio2;


public class Main {
    public static void main(String[] args) {
       

       GameElementFactory pcFactory = new PCFactory();
Character pcWarrior = pcFactory.createWarrior();
Weapon pcWeapon = pcFactory.createWeapon();

pcWarrior.attack();
pcWeapon.use();

System.out.println();

GameElementFactory mobileFactory = new MobileFactory();
Character mobileWarrior = mobileFactory.createWarrior();
Weapon mobileWeapon = mobileFactory.createWeapon();

mobileWarrior.attack();
mobileWeapon.use();

    }
}

