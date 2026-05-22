public class Main {
    public static void main(String[] args) {

        //Переменная для стоимости билета
        //int ticketPrice = 13_676; //можно взять любое значение
        //Переменная для количества рублей за одну миллю
        //int rublesPerMile = 20;
        //Рассчитываем количество миль
        //int bonusMiles = ticketPrice / rublesPerMile;
        //Выводим результат
        //System.out.println("Начисленно миль: " + bonusMiles);

        BonusMilesService service = new BonusMilesService();
        int price = 10_000;
        int miles = service.calculate(price); // должно получиться 500
        System.out.println(miles);
    }
}
