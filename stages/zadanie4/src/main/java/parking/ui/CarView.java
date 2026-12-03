package parking.ui;

import javafx.scene.Cursor;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

/**
 * Внешний вид машины (вид сверху) + данные, нужные для перетаскивания.
 * Это StackPane: все элементы лежат стопкой по центру друг на друге.
 */
public class CarView extends StackPane {

    public static final double WIDTH = 100;
    public static final double HEIGHT = 52;

    private final String plate;
    private int spotNumber = 0;   // 0 = машина на исходном поле, 1..20 = стоит на месте
    private int fieldSlot;        // из какой ячейки поля машина взята
    private double homeX;         // куда возвращать машину при неудаче
    private double homeY;
    private double dragOffsetX;   // где именно мышь схватила машину
    private double dragOffsetY;

    public CarView(String plate, Color color) {
        this.plate = plate;

        // Фиксируем размер, чтобы машина не растягивалась
        setPrefSize(WIDTH, HEIGHT);
        setMinSize(WIDTH, HEIGHT);
        setMaxSize(WIDTH, HEIGHT);
        setCursor(Cursor.HAND);

        Rectangle body = new Rectangle(WIDTH, HEIGHT, color);       // кузов
        body.setArcWidth(26);
        body.setArcHeight(26);
        body.setStroke(Color.BLACK);

        Rectangle frontGlass = new Rectangle(10, 36, Color.LIGHTSKYBLUE); // лобовое стекло
        frontGlass.setTranslateX(40);
        Rectangle rearGlass = new Rectangle(10, 36, Color.LIGHTSKYBLUE);  // заднее стекло
        rearGlass.setTranslateX(-40);

        Rectangle roof = new Rectangle(66, 32, Color.WHITESMOKE);    // крыша
        roof.setArcWidth(8);
        roof.setArcHeight(8);

        Text plateText = new Text(plate);                            // номер на крыше
        plateText.setFont(Font.font("Arial", FontWeight.BOLD, 11));

        getChildren().addAll(body, frontGlass, rearGlass, roof, plateText);
    }

    public String getPlate() { return plate; }

    public int getSpotNumber() { return spotNumber; }
    public void setSpotNumber(int spotNumber) { this.spotNumber = spotNumber; }
    public boolean isParked() { return spotNumber != 0; }

    public int getFieldSlot() { return fieldSlot; }
    public void setFieldSlot(int fieldSlot) { this.fieldSlot = fieldSlot; }

    public void setHome(double x, double y) { this.homeX = x; this.homeY = y; }
    public double getHomeX() { return homeX; }
    public double getHomeY() { return homeY; }

    public double getDragOffsetX() { return dragOffsetX; }
    public double getDragOffsetY() { return dragOffsetY; }
    public void setDragOffset(double x, double y) { this.dragOffsetX = x; this.dragOffsetY = y; }
}
