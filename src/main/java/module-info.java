module com.unoeste.heapanimation {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.unoeste.heapanimation to javafx.fxml;
    exports com.unoeste.heapanimation;
}