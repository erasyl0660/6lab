import java.util.*;



interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount) {
        System.out.println("💳 Оплата " + amount + " тенге банковской картой: " + cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    public void pay(double amount) {
        System.out.println("📧 Оплата " + amount + " тенге через PayPal: " + email);
    }
}

class CryptoPayment implements PaymentStrategy {
    private String wallet;

    public CryptoPayment(String wallet) {
        this.wallet = wallet;
    }

    public void pay(double amount) {
        System.out.println("₿ Оплата " + amount + " тенге криптовалютой. Кошелек: " + wallet);
    }
}

class PaymentContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Стратегия оплаты не выбрана!");
            return;
        }
        strategy.pay(amount);
    }
}



interface Observer {
    void update(double usdRate);
}

interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

class CurrencyExchange implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private double usdRate;

    public void setUsdRate(double usdRate) {
        this.usdRate = usdRate;
        notifyObservers();
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(usdRate);
        }
    }
}

class BankApp implements Observer {
    public void update(double usdRate) {
        System.out.println("🏦 BankApp: Новый курс USD = " + usdRate);
    }
}

class TradingBot implements Observer {
    public void update(double usdRate) {
        if (usdRate > 500) {
            System.out.println("📈 TradingBot: Курс высокий! Продаём доллар!");
        } else {
            System.out.println("📉 TradingBot: Курс низкий! Покупаем доллар!");
        }
    }
}

class NewsAgency implements Observer {
    public void update(double usdRate) {
        System.out.println("📰 NewsAgency: Срочная новость! USD = " + usdRate);
    }
}



public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите способ оплаты:");
        System.out.println("1 - Банковская карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");

        int choice = scanner.nextInt();
        scanner.nextLine();

        PaymentContext context = new PaymentContext();

        switch (choice) {
            case 1:
                System.out.print("Введите номер карты: ");
                String card = scanner.nextLine();
                context.setStrategy(new CreditCardPayment(card));
                break;
            case 2:
                System.out.print("Введите email: ");
                String email = scanner.nextLine();
                context.setStrategy(new PayPalPayment(email));
                break;
            case 3:
                System.out.print("Введите адрес кошелька: ");
                String wallet = scanner.nextLine();
                context.setStrategy(new CryptoPayment(wallet));
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        System.out.print("Введите сумму оплаты: ");
        double amount = scanner.nextDouble();
        context.executePayment(amount);

        System.out.println("\n=== Демонстрация Observer ===");

        CurrencyExchange exchange = new CurrencyExchange();

        Observer bankApp = new BankApp();
        Observer bot = new TradingBot();
        Observer news = new NewsAgency();

        exchange.addObserver(bankApp);
        exchange.addObserver(bot);
        exchange.addObserver(news);

        System.out.println("\nИзменение курса до 480:");
        exchange.setUsdRate(480);

        System.out.println("\nИзменение курса до 520:");
        exchange.setUsdRate(520);

        scanner.close();
    }
}