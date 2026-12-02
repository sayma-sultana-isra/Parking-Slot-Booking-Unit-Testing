package parking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WalletTest {

    @Test
    void newWallet() {
        Wallet wallet = new Wallet();

        assertEquals(0.0, wallet.getBalance());
    }

    @Test
    void startBalance() {
        Wallet wallet = new Wallet(500.0);

        assertEquals(500.0, wallet.getBalance());
    }

    @Test
    void addMoney() {
        Wallet wallet = new Wallet(100.0);

        wallet.addFunds(50.0);

        assertEquals(150.0, wallet.getBalance());
    }

    @Test
    void addZero() {
        Wallet wallet = new Wallet(100.0);

        assertThrows(
                InvalidAmountException.class,
                () -> wallet.addFunds(0)
        );
    }

    @Test
    void addNegative() {
        Wallet wallet = new Wallet(100.0);

        assertThrows(
                InvalidAmountException.class,
                () -> wallet.addFunds(-50.0)
        );
    }

    @Test
    void deductMoney() {
        Wallet wallet = new Wallet(100.0);

        wallet.deductFunds(40.0);

        assertEquals(60.0, wallet.getBalance());
    }

    @Test
    void deductExact() {
        Wallet wallet = new Wallet(100.0);

        wallet.deductFunds(100.0);

        assertEquals(0.0, wallet.getBalance());
    }

    @Test
    void deductMore() {
        Wallet wallet = new Wallet(100.0);

        assertThrows(
                InsufficientFundsException.class,
                () -> wallet.deductFunds(150.0)
        );
    }

    @Test
    void deductZero() {
        Wallet wallet = new Wallet(100.0);

        assertThrows(
                InvalidAmountException.class,
                () -> wallet.deductFunds(0)
        );
    }

    @Test
    void deductNegative() {
        Wallet wallet = new Wallet(100.0);

        assertThrows(
                InvalidAmountException.class,
                () -> wallet.deductFunds(-50.0)
        );
    }

    @Test
    void transferMoney() {
        Wallet from = new Wallet(100.0);
        Wallet to = new Wallet(50.0);

        from.transferFunds(to, 30.0);

        assertEquals(70.0, from.getBalance());
        assertEquals(80.0, to.getBalance());
    }

    @Test
    void transferExact() {
        Wallet from = new Wallet(100.0);
        Wallet to = new Wallet(50.0);

        from.transferFunds(to, 100.0);

        assertEquals(0.0, from.getBalance());
        assertEquals(150.0, to.getBalance());
    }

    @Test
    void transferMore() {
        Wallet from = new Wallet(100.0);
        Wallet to = new Wallet(50.0);

        assertThrows(
                InsufficientFundsException.class,
                () -> from.transferFunds(to, 150.0)
        );

        assertEquals(100.0, from.getBalance());
        assertEquals(50.0, to.getBalance());
    }

    @Test
    void transferZero() {
        Wallet from = new Wallet(100.0);
        Wallet to = new Wallet(50.0);

        assertThrows(
                InvalidAmountException.class,
                () -> from.transferFunds(to, 0)
        );
    }

    @Test
    void transferNegative() {
        Wallet from = new Wallet(100.0);
        Wallet to = new Wallet(50.0);

        assertThrows(
                InvalidAmountException.class,
                () -> from.transferFunds(to, -20.0)
        );
    }

    @Test
    void transferNull() {
        Wallet wallet = new Wallet(100.0);

        assertThrows(
                NullPointerException.class,
                () -> wallet.transferFunds(null, 20.0)
        );
    }
}