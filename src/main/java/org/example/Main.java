package com.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.LinkedList;

/**
 * Окно приложения
 * Содержит элементы управления для настройки генерации,
 * поле результата, кнопку копирования и список истории
 */
public class Main extends Application {
    private static final Logger log = LogManager.getLogger(Main.class);
    private final PassGen pg = new PassGen();
    private final LinkedList<String> hist = new LinkedList<>();
    /**
     * Инициализирует и отображает главное окно
     * @param st главное окно приложения
     */
    @Override
    public void start(Stage st) {
        st.setTitle("Генератор паролей");
        Spinner<Integer> splen = new Spinner<>(1, 1000000, 10);
        TextField editor = splen.getEditor();
        editor.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                editor.setText(oldValue);
            }
        });
        splen.setEditable(true);
        CheckBox cbru = new CheckBox("Русские");
        CheckBox cbeng = new CheckBox("Английские");
        CheckBox cbup = new CheckBox("Заглавные");
        CheckBox cblow = new CheckBox("Строчные");
        CheckBox cbspec = new CheckBox("Спецсимволы");
        CheckBox cbdig = new CheckBox("Цифры");
        CheckBox cbreq = new CheckBox("Обязательные цифры");
        TextField tfre = new TextField();
        tfre.setPromptText("123");
        tfre.setDisable(true);
        cbreq.selectedProperty().addListener((o, ov, nv) -> tfre.setDisable(!nv));

        TextArea tares = new TextArea();
        tares.setEditable(false);
        tares.setWrapText(true);
        tares.setPrefHeight(60);

        Button btn = new Button("Сгенерировать");
        btn.setMaxWidth(Double.MAX_VALUE);
        Button btncopy = new Button("Копировать");
        btncopy.setMaxWidth(Double.MAX_VALUE);
        btncopy.setDisable(true);
        ListView<String> histview = new ListView<>();
        histview.setPrefHeight(100);

        btn.setOnAction(e -> {
            try {
                PassSettings s = new PassSettings(
                        splen.getValue(),
                        cbru.isSelected(),
                        cbeng.isSelected(),
                        cbup.isSelected(),
                        cblow.isSelected(),
                        cbspec.isSelected(),
                        cbdig.isSelected(),
                        cbreq.isSelected(),
                        tfre.getText()
                );
                String pwd = pg.gen(s);
                tares.setText(pwd);
                btncopy.setText("Копировать в буфер обмена");
                btncopy.setDisable(false);
                addhist(pwd, histview);
            } catch (IllegalArgumentException ex) {
                tares.setText("ошибка: " + ex.getMessage());
                btncopy.setDisable(true);
            } catch (Exception ex) {
                tares.setText("сбой: " + ex.getMessage());
                btncopy.setDisable(true);
            }
        });

        btncopy.setOnAction(e -> {
            String pwd = tares.getText();
            if (pwd == null || pwd.isEmpty()) return;
            ClipboardContent cc = new ClipboardContent();
            cc.putString(pwd);
            Clipboard.getSystemClipboard().setContent(cc);
            btncopy.setText("Скопировано");
            log.info("Пароль скопирован в буфер обмена");
        });

        histview.setOnMouseClicked(e -> {
            String sel = histview.getSelectionModel().getSelectedItem();
            if (sel != null) {
                tares.setText(sel);
                btncopy.setDisable(false);
                btncopy.setText("Копировать в буфер обмена");
                log.info("Пароль выбран из истории");
            }
        });

        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);
        gp.add(new Label("Длина:"), 0, 0);
        gp.add(splen, 1, 0);
        gp.add(cbru, 0, 1);
        gp.add(cbeng, 1, 1);
        gp.add(cbup, 0, 2);
        gp.add(cblow, 1, 2);
        gp.add(cbspec, 0, 3);
        gp.add(cbdig, 1, 3);
        gp.add(cbreq, 0, 4);
        gp.add(tfre, 1, 4);

        VBox vb = new VBox(15, gp, btn, tares, btncopy, new Label("История:"), histview);
        vb.setPadding(new Insets(20));
        st.setScene(new Scene(vb, 400, 520));
        st.show();
    }

    private void addhist(String pwd, ListView<String> lv) {
        hist.addFirst(pwd);
        while (hist.size() > 4) {
            hist.removeLast();
        }
        lv.getItems().setAll(hist);
    }
    /**
     * Точка входа приложения
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        launch(args);
    }
}