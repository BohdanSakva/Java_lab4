// Основний клас (Демонстрація зв'язків)
public class MusicStore {
    public static void main(String[] args) {
        // Композиція: Інструмент складається зі струн (струни не існують без інструмента)
        Guitar guitar = new Guitar("Yamaha");
        guitar.play();

        // Агрегація: Магазин має інструменти (інструменти існують окремо від магазину)
        Store myStore = new Store();
        myStore.addInstrument(guitar);

        // Асоціація: Використання локального класу для опису музиканта
        myStore.perform(guitar);
    }
}

// Базовий клас
class Guitar {
    private String brand;
    private Strings strings; // Композиція (об'єкт Strings створюється всередині)

    public Guitar(String brand) {
        this.brand = brand;
        this.strings = new Strings();
    }

    public void play() {
        System.out.println("Грає гітара: " + brand);
        strings.vibrate();
    }

    // Вкладений клас (static nested)
    static class Strings {
        void vibrate() {
            System.out.println("Струни вібрують.");
        }
    }
}

// Клас для агрегації
class Store {
    private Guitar guitar;

    public void addInstrument(Guitar g) {
        this.guitar = g;
    }

    // Локальний клас всередині методу
    public void perform(Guitar g) {
        class Musician {
            void playSong() {
                System.out.println("Музикант грає на інструменті.");
            }
        }
        Musician m = new Musician();
        m.playSong();
    }
}