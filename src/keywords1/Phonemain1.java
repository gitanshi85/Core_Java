package keywords1;


public class Phonemain1 {
public static void main(String[] args) {
	Phone1 pp= new Phone1(1200);

    pp.alarm();
    pp.calling();
    pp.camear();
    System.out.println("");
    
    SmartPhone1 sm = new SmartPhone1(4200);
    sm.ram();
    sm.calling();
    sm.storage();
    sm.alarm();
    sm.camera();
    //sm.display();
}
}
