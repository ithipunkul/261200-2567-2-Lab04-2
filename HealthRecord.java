public class HealthRecord {
    private int  height;
    private static final int MIN_PERMITTED_HEIGHT = 50;
    private static final int MAX_PERMITTED_HEIGHT = 175;
    private static final int DEFAULT_HEIGHT = 100;
    private static  int tallestHeight = 0;
    private static  int shortestHeight = Integer.MAX_VALUE;   //ตั้งเป็น0ไม่ได้เพราะจะไม่เข้าcondition ตั้งเป็น1000
    private static int counter = 0;
    private static double averageHeight = 0.0;

    public HealthRecord(int height) {
        counter++;
        setHeight(height);
    }
    public void setHeight(int height) {  //public setter
        int validatedHeight;
        if (height > MIN_PERMITTED_HEIGHT && height<MAX_PERMITTED_HEIGHT) {
            this.height = height;
            validatedHeight = height;
        } else {    // 55เข้าแต่ heightถุกกำหนดเป็น default
            this.height = DEFAULT_HEIGHT;
            validatedHeight = DEFAULT_HEIGHT;
        }
        //after validation
        averageHeight = (averageHeight*(counter-1) + validatedHeight) / counter;
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height< shortestHeight) { // 55<1000
            shortestHeight = this.height;
        }
    }
    public int getHeight() {return this.height;} //getter
    public static double getAverageHeight() {return HealthRecord.averageHeight;} //getter
    public static int getTallestHeight() {
        return HealthRecord.tallestHeight;
    }
    public static int getShortestHeight() {
        return HealthRecord.shortestHeight;
    }

    public void displayDetails() {
        System.out.println("Height (cm): " + getHeight());
    }
    public static void displayClassDetails() {
        System.out.println("The tallest height (cm): " + getTallestHeight());
        System.out.println("The shortest height (cm): " + getShortestHeight());
        System.out.println("The average height (cm): " + getAverageHeight());
    }
}
