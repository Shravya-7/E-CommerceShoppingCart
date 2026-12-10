package persistence;

import cart.Cart;

import java.io.*;

public class CartPersistence {

    private CartPersistence() {}

    public static void save(
            Cart cart,
            String fileName)
            throws SaveLoadException {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(fileName))) {

            out.writeObject(cart);

        } catch (IOException e) {

            throw new SaveLoadException(
                    "Unable to save cart.",
                    e);
        }
    }

    public static Cart load(
            String fileName)
            throws SaveLoadException {

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream(fileName))) {

            return (Cart) in.readObject();

        } catch (IOException |
                 ClassNotFoundException e) {

            throw new SaveLoadException(
                    "Unable to load cart.",
                    e);
        }
    }
}
