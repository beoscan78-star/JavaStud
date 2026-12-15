public class App {
    public static void main(String[] args) throws Exception {
        class Phone{
            int number = 0;
            String model = "Undefind";
            double weight = 150.50;

            public void display(){
                System.out.printf("Номер: %d, модель: %s, вес: %.2f \n", number, model, weight);
            }

            public void receiveCall(int num){
                System.out.printf("Звонит %d\n", num);
            }

            public int getNumber(){
                return number;
            }

            public Phone(int number, String model, double weight){ // конструктор с 3 параметрами
                this.number = number;
                this.model = model;
                this.weight = weight;
            }

            public Phone(int number, String model){ // конструктор с 2 параметрами
                this.number = number;
                this.model = model;
                this.weight = 100.00;
            }

            public Phone(){ // конструктор без параметров
                this.number = 0;
                this.model = "Undefind";
                this.weight = 100.00;

            }

            public void receiveCall(String model, int number){ // перегруженная функция
                System.out.printf("Звонит модель %s ее номер %d\n", model, number);
            }

            public void sendMessage(int... phoneNumbers){ // Метаод с аругментами переменной длинны, на эту казывают точечки... бяк
            
                for (int number : phoneNumbers) { // создается массив или список поэтому в нем легко работать с for each
            System.out.println(number);
            }
        }


        }

        Phone Poco = new Phone(291579199, "PocoX3", 200.05);

        Phone Xiaomi = new Phone(281588188, "Xiaomi mp3", 90.0);

        Phone Huawei = new Phone(171477177, "Redmi note 10s", 100.10);


        Poco.display();
        Huawei.display();
        Xiaomi.display();

        Poco.receiveCall(1747717);
        
        Poco.getNumber();
        Huawei.getNumber();
        Xiaomi.getNumber();

        Xiaomi = new Phone(281588188, "Xiaomi mp3"); // вызов конструктора с 2мя параметрами
        Huawei = new Phone(); // вызов конструктора без параметров 
        Poco.display();
        Huawei.display();
        Xiaomi.display();

        Poco.receiveCall("Redmi note 10s", 171477177);

        Poco.sendMessage(171477177, 281588188);
    }
}
