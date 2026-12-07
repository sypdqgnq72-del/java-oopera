public class Theatre {
    public static void main(String[] args) {

        Actor actor1 = new Actor("Андрей", "Пушка", Gender.MALE, 150);
        Actor actor2 = new Actor("Максим", "Молярный", Gender.MALE, 170);
        Actor actor3 = new Actor("Александра", "Иванова", Gender.FEMALE, 165);
        Director director1 = new Director("Евгений", "Ленкевич", Gender.MALE, 12);
        Director director2 = new Director("Диана", "Казарян", Gender.FEMALE, 8);
        Person musicAuthor = new Person("Пётр", "Чайковский", Gender.MALE);
        Person choreographer = new Person("Михаил", "Фокин", Gender.MALE);

        Show show = new Show("Ревизор", 120, director1);
        Opera opera = new Opera("Евгений Онегин", 180,
                director2,
                musicAuthor,
                "История любви и упущенных возможностей",
                40
        );
        Ballet ballet = new Ballet("Лебединое озеро", 140,
                director1,
                musicAuthor,
                "История принцессы Одетты",
                choreographer
        );
        show.addActor(actor1);
        show.addActor(actor2);



        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor3);

        System.out.println("Актёры спектакля:");
        show.printActors();

        System.out.println("Актёры оперы:");
        opera.printActors();

        System.out.println("Актёры балета:");
        ballet.printActors();


        System.out.println("После замены актёра:");
        show.replaceActor("Пушка", actor3);
        show.printActors();

        System.out.println("Попытка заменить отсутствующего актёра:");
        opera.replaceActor("Саенко", actor1);

        System.out.println("Либретто оперы:");
        opera.printLibretto();

        System.out.println("Либретто балета:");
        ballet.printLibretto();

        System.out.println("Режиссёр спектакля:");
        show.printDirector();

        System.out.println("Режиссёр оперы:");
        opera.printDirector();

        System.out.println("Режиссёр балета:");
        ballet.printDirector();


        System.out.println("Проверка дубликатов:");

        show.addActor(new Actor("Александра", "Иванова", Gender.FEMALE, 165));
        show.printActors();
    }
}
