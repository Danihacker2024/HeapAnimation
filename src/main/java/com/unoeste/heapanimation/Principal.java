package com.unoeste.heapanimation;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Font;

import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Principal extends Application {
    AnchorPane pane;
    Button botao_inicio;
    Button botao_reinicio;
    private Button vetButtonsArvore[];
    private Button vetButtons[];
    private int vet[];
    private Label LabelCodigo;
    FilaCod filaCod;
    private Label LabelPai;
    private Label LabelF1;
    private Label LabelF2;
    private Label LabelmaiorF;
    private Label Labelaux;
    private Label LabelTL;
    int velocidade=1500;
    private Button acelerarButton;
    private Button desacelarButton;
    private FilaVar filaVar;

    public static void main(String[] args) {
        launch(args);
    }

    private boolean MostraCodigo(NoString auxCod) {
        Platform.runLater(() -> {
            LabelCodigo.setText(auxCod.getCodigo());
            if (auxCod.isMudouVariavel()) {
                NoVariaveis variaveis = filaVar.retiraInicio();
                if (variaveis != null) {
                    LabelPai.setText("Posição do Pai:");
                    LabelF1.setText("Posição do Filho 1:");
                    LabelF2.setText("Posição do Filho 2:");
                    LabelmaiorF.setText("Maior Filho:");
                    Labelaux.setText("Auxiliar:");
                    LabelTL.setText("Tamanho: " + variaveis.getTL());
                    if (variaveis.getPai() != -1)
                        LabelPai.setText("Posição do Pai: " + variaveis.getPai() + "; Valor no vetor: "+ vetButtons[variaveis.getPai()].getText() + ";");
                    if (variaveis.getF1() != -1)
                        LabelF1.setText("Posição do Filho 1: " + variaveis.getF1() + "; Valor no vetor: "+ vetButtons[variaveis.getF1()].getText() + ";");
                    if (variaveis.getF2() != -1)
                        LabelF2.setText("Posição do Filho 2: " + variaveis.getF2() + "; Valor no vetor: "+ vetButtons[variaveis.getF2()].getText() + ";");
                    if (variaveis.getMaiorF() != -1)
                        LabelmaiorF.setText("Maior Filho: " + variaveis.getMaiorF());
                    if (variaveis.getAux() != -1)
                        Labelaux.setText("Auxiliar: " + variaveis.getAux());
                }
            }
        });
        try {
            Thread.sleep(velocidade);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return auxCod.getCodigo().equals("vet[maiorF] = aux;") || auxCod.getCodigo().equals("vet[TL-1] = aux;");
    }


    private void andaComFila(FilaPOS fila){
        NoString auxCod = filaCod.retiraInicio();
        boolean flag;
        while(auxCod!=null) {
            flag = MostraCodigo(auxCod);
            if(flag) {
                NoPOS aux = fila.retiraInicio();
                if (aux != null) {
                    String estiloDestaque = "-fx-background-color: #FFEB3B; -fx-text-fill: black; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 50; -fx-min-width: 45px; -fx-min-height: 45px;";
                    String estiloOriginal = "-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 50; -fx-min-width: 45px; -fx-min-height: 45px;";
                    Platform.runLater(() -> {
                        vetButtons[aux.getPosX()].setStyle(estiloDestaque);
                        vetButtons[aux.getPosY()].setStyle(estiloDestaque);
                        vetButtonsArvore[aux.getPosX()].setStyle(estiloDestaque);
                        vetButtonsArvore[aux.getPosY()].setStyle(estiloDestaque);
                    });
                    move_botoesArvore(aux.getPosX(), aux.getPosY());
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    move_botoes(aux.getPosX(), aux.getPosY());
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    Platform.runLater(() -> {
                        vetButtons[aux.getPosX()].setStyle(estiloOriginal);
                        vetButtons[aux.getPosY()].setStyle(estiloOriginal);
                        vetButtonsArvore[aux.getPosX()].setStyle(estiloOriginal);
                        vetButtonsArvore[aux.getPosY()].setStyle(estiloOriginal);
                    });
                }
            }
            auxCod = filaCod.retiraInicio();
        }
    }

    private int numeroAleatorio(){
        Random random = new Random();
        return random.nextInt(0, 100);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Pesquisa e Ordenacao");
        pane = new AnchorPane();
        pane.setStyle("-fx-background-color: #eef2f5;");
        String estiloBotaoPrincipal = "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        String estiloBotaoSecundario = "-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        String estiloNoArrArvore = "-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 50; -fx-min-width: 45px; -fx-min-height: 45px;";
        String estiloPainelLateral = "-fx-background-color: #ffffff; -fx-padding: 15; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 4);";
        botao_inicio = new Button();
        botao_inicio.setStyle(estiloBotaoPrincipal);
        botao_inicio.setLayoutX(30);
        botao_inicio.setLayoutY(100);
        botao_inicio.setText("Iniciar");
        botao_inicio.setOnAction(e -> {
            botao_inicio.setDisable(true);
            botao_reinicio.setDisable(true);
            FilaPOS fila = HeapSort();
            new Thread(() -> {
                andaComFila(fila);
                Platform.runLater(() -> {
                    botao_inicio.setDisable(false);
                    botao_reinicio.setDisable(false);
                });
            }).start();
        });
        pane.getChildren().add(botao_inicio);
        botao_reinicio = new Button();
        botao_reinicio.setStyle(estiloBotaoSecundario);
        botao_reinicio.setLayoutX(100);
        botao_reinicio.setLayoutY(100);
        botao_reinicio.setText("Reiniciar");
        botao_reinicio.setOnAction(e -> {
            try {
                start(stage);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        pane.getChildren().add(botao_reinicio);
        acelerarButton = new Button();
        acelerarButton.setStyle(estiloBotaoSecundario);
        acelerarButton.setLayoutX(180);
        acelerarButton.setLayoutY(100);
        acelerarButton.setText("Acelerar");
        acelerarButton.setOnAction(e -> {
           velocidade=50;
        });
        pane.getChildren().add(acelerarButton);
        desacelarButton = new Button();
        desacelarButton.setStyle(estiloBotaoSecundario);
        desacelarButton.setLayoutX(250);
        desacelarButton.setLayoutY(100);
        desacelarButton.setText("Desacelar");
        desacelarButton.setOnAction(e -> {
            velocidade=1500;
        });
        pane.getChildren().add(desacelarButton);
        vetButtonsArvore = new Button[7];
        vetButtons = new Button[7];
        vet = new int[7];
        int num = numeroAleatorio();
        vetButtonsArvore[0] = new Button(String.valueOf(num));
        vet[0] = num;
        vetButtons[0] = new Button(String.valueOf(num));
        vetButtons[0].setStyle(estiloNoArrArvore);
        vetButtonsArvore[0].setStyle(estiloNoArrArvore);
        vetButtons[0].setLayoutX(120);
        vetButtons[0].setLayoutY(500);
        vetButtons[0].setMinHeight(40);
        vetButtons[0].setMinWidth(40);
        vetButtons[0].setFont(new Font(14));
        pane.getChildren().add(vetButtons[0]);
        vetButtonsArvore[0].setLayoutX(340);
        vetButtonsArvore[0].setLayoutY(100);
        vetButtonsArvore[0].setMinHeight(40);
        vetButtonsArvore[0].setMinWidth(40);
        vetButtonsArvore[0].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[0]);
        num = numeroAleatorio();
        vetButtonsArvore[1] = new Button(String.valueOf(num));
        vet[1] = num;
        vetButtons[1] = new Button(String.valueOf(num));
        vetButtons[1].setStyle(estiloNoArrArvore);
        vetButtonsArvore[1].setStyle(estiloNoArrArvore);
        vetButtons[1].setLayoutX(200);
        vetButtons[1].setLayoutY(500);
        vetButtons[1].setMinHeight(40);
        vetButtons[1].setMinWidth(40);
        vetButtons[1].setFont(new Font(14));
        pane.getChildren().add(vetButtons[1]);
        vetButtonsArvore[1].setLayoutX(200);
        vetButtonsArvore[1].setLayoutY(200);
        vetButtonsArvore[1].setMinHeight(40);
        vetButtonsArvore[1].setMinWidth(40);
        vetButtonsArvore[1].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[1]);
        num = numeroAleatorio();
        vetButtonsArvore[2] = new Button(String.valueOf(num));
        vet[2] = num;
        vetButtons[2] = new Button(String.valueOf(num));
        vetButtons[2].setStyle(estiloNoArrArvore);
        vetButtonsArvore[2].setStyle(estiloNoArrArvore);
        vetButtons[2].setLayoutX(280);
        vetButtons[2].setLayoutY(500);
        vetButtons[2].setMinHeight(40);
        vetButtons[2].setMinWidth(40);
        vetButtons[2].setFont(new Font(14));
        pane.getChildren().add(vetButtons[2]);
        vetButtonsArvore[2].setLayoutX(480);
        vetButtonsArvore[2].setLayoutY(200);
        vetButtonsArvore[2].setMinHeight(40);
        vetButtonsArvore[2].setMinWidth(40);
        vetButtonsArvore[2].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[2]);
        num = numeroAleatorio();
        vetButtonsArvore[3] = new Button(String.valueOf(num));
        vet[3] = num;
        vetButtons[3] = new Button(String.valueOf(num));
        vetButtons[3].setStyle(estiloNoArrArvore);
        vetButtonsArvore[3].setStyle(estiloNoArrArvore);
        vetButtons[3].setLayoutX(360);
        vetButtons[3].setLayoutY(500);
        vetButtons[3].setMinHeight(40);
        vetButtons[3].setMinWidth(40);
        vetButtons[3].setFont(new Font(14));
        pane.getChildren().add(vetButtons[3]);
        vetButtonsArvore[3].setLayoutX(120);
        vetButtonsArvore[3].setLayoutY(300);
        vetButtonsArvore[3].setMinHeight(40);
        vetButtonsArvore[3].setMinWidth(40);
        vetButtonsArvore[3].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[3]);
        num = numeroAleatorio();
        vetButtonsArvore[4] = new Button(String.valueOf(num));
        vet[4] = num;
        vetButtons[4] = new Button(String.valueOf(num));
        vetButtons[4].setStyle(estiloNoArrArvore);
        vetButtonsArvore[4].setStyle(estiloNoArrArvore);
        vetButtons[4].setLayoutX(440);
        vetButtons[4].setLayoutY(500);
        vetButtons[4].setMinHeight(40);
        vetButtons[4].setMinWidth(40);
        vetButtons[4].setFont(new Font(14));
        pane.getChildren().add(vetButtons[4]);
        vetButtonsArvore[4].setLayoutX(280);
        vetButtonsArvore[4].setLayoutY(300);
        vetButtonsArvore[4].setMinHeight(40);
        vetButtonsArvore[4].setMinWidth(40);
        vetButtonsArvore[4].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[4]);
        num = numeroAleatorio();
        vetButtonsArvore[5] = new Button(String.valueOf(num));
        vet[5] = num;
        vetButtons[5] = new Button(String.valueOf(num));
        vetButtons[5].setStyle(estiloNoArrArvore);
        vetButtonsArvore[5].setStyle(estiloNoArrArvore);
        vetButtons[5].setLayoutX(520);
        vetButtons[5].setLayoutY(500);
        vetButtons[5].setMinHeight(40);
        vetButtons[5].setMinWidth(40);
        vetButtons[5].setFont(new Font(14));
        pane.getChildren().add(vetButtons[5]);
        vetButtonsArvore[5].setLayoutX(400);
        vetButtonsArvore[5].setLayoutY(300);
        vetButtonsArvore[5].setMinHeight(40);
        vetButtonsArvore[5].setMinWidth(40);
        vetButtonsArvore[5].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[5]);
        num = numeroAleatorio();
        vetButtonsArvore[6] = new Button(String.valueOf(num));
        vet[6] = num;
        vetButtons[6] = new Button(String.valueOf(num));
        vetButtons[6].setStyle(estiloNoArrArvore);
        vetButtonsArvore[6].setStyle(estiloNoArrArvore);
        vetButtons[6].setLayoutX(600);
        vetButtons[6].setLayoutY(500);
        vetButtons[6].setMinHeight(40);
        vetButtons[6].setMinWidth(40);
        vetButtons[6].setFont(new Font(14));
        pane.getChildren().add(vetButtons[6]);
        vetButtonsArvore[6].setLayoutX(560);
        vetButtonsArvore[6].setLayoutY(300);
        vetButtonsArvore[6].setMinHeight(40);
        vetButtonsArvore[6].setMinWidth(40);
        vetButtonsArvore[6].setFont(new Font(14));
        pane.getChildren().add(vetButtonsArvore[6]);

        LabelCodigo = new Label(); LabelCodigo.setFont(new Font("Consolas", 15)); LabelCodigo.setStyle("-fx-text-fill: #D32F2F; -fx-font-weight: bold;");
        LabelPai = new Label(); LabelPai.setFont(new Font("Arial", 14));
        LabelF1 = new Label(); LabelF1.setFont(new Font("Arial", 14));
        LabelF2 = new Label(); LabelF2.setFont(new Font("Arial", 14));
        LabelmaiorF = new Label(); LabelmaiorF.setFont(new Font("Arial", 14));
        LabelTL = new Label(); LabelTL.setFont(new Font("Arial", 14));
        Labelaux = new Label(); Labelaux.setFont(new Font("Arial", 14));


        VBox painelLateral = new VBox(10);
        painelLateral.getChildren().addAll(
                new Label("--- CÓDIGO E STATUS ---"),
                LabelCodigo, LabelPai, LabelF1, LabelF2, LabelmaiorF, LabelTL, Labelaux
        );


        painelLateral.setLayoutX(620);
        painelLateral.setLayoutY(50);
        painelLateral.setPrefWidth(290);
        painelLateral.setStyle(estiloPainelLateral);


        pane.getChildren().add(painelLateral);
        Scene scene = new Scene(pane, 950, 600);
        stage.setScene(scene);
        stage.show();
    }

    public void move_botoes(int permutaX, int permutaY) {
        CountDownLatch latch = new CountDownLatch(1);
        double x1 = vetButtons[permutaX].getLayoutX();
        double x2 = vetButtons[permutaY].getLayoutX();



        int dist = (int) Math.abs(x2 - x1);
        int steps = dist / 5;

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() {

                try {
                    for (int i = 0; i < 10; i++) {
                        Platform.runLater(() -> {
                            vetButtons[permutaX].setLayoutY(vetButtons[permutaX].getLayoutY() + 5);
                            vetButtons[permutaY].setLayoutY(vetButtons[permutaY].getLayoutY() - 5);
                        });
                        Thread.sleep(50);
                    }

                    for (int i = 0; i < steps; i++) {
                        final int step = i;
                        Platform.runLater(() -> {
                            vetButtons[permutaX].setLayoutX(x1 + (step + 1) * 5);
                            vetButtons[permutaY].setLayoutX(x2 - (step + 1) * 5);
                        });
                        Thread.sleep(50);
                    }
                    for (int i = 0; i < 10; i++) {
                        Platform.runLater(() -> {
                            if(vetButtons[permutaX].getLayoutX()!=x2)
                                vetButtons[permutaX].setLayoutX(x2);
                            else if(vetButtons[permutaX].getLayoutX()!=x1)
                                vetButtons[permutaY].setLayoutX(x1);
                            vetButtons[permutaX].setLayoutY(vetButtons[permutaX].getLayoutY() - 5);
                            vetButtons[permutaY].setLayoutY(vetButtons[permutaY].getLayoutY() + 5);
                        });
                        Thread.sleep(50);
                    }

                    Platform.runLater(() -> {
                        Button aux = vetButtons[permutaX];
                        vetButtons[permutaX] = vetButtons[permutaY];
                        vetButtons[permutaY] = aux;
                    });

                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }

                return null;
            }
        };
        Thread thread = new Thread(task);
        thread.start();

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void move_botoesArvore(int permutaX, int permutaY) {
        CountDownLatch latch = new CountDownLatch(1);


        double x1 = vetButtonsArvore[permutaX].getLayoutX();
        double y1 = vetButtonsArvore[permutaX].getLayoutY();

        double x2 = vetButtonsArvore[permutaY].getLayoutX();
        double y2 = vetButtonsArvore[permutaY].getLayoutY();

        int steps = 20;

        double dx = (x2 - x1) / steps;
        double dy = (y2 - y1) / steps;

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() {
                try {

                    for (int i = 0; i < steps; i++) {
                        Platform.runLater(() -> {

                            vetButtonsArvore[permutaX].setLayoutX(vetButtonsArvore[permutaX].getLayoutX() + dx);
                            vetButtonsArvore[permutaX].setLayoutY(vetButtonsArvore[permutaX].getLayoutY() + dy);


                            vetButtonsArvore[permutaY].setLayoutX(vetButtonsArvore[permutaY].getLayoutX() - dx);
                            vetButtonsArvore[permutaY].setLayoutY(vetButtonsArvore[permutaY].getLayoutY() - dy);
                        });
                        Thread.sleep(50);
                    }


                    Platform.runLater(() -> {

                        vetButtonsArvore[permutaX].setLayoutX(x2);
                        vetButtonsArvore[permutaX].setLayoutY(y2);

                        vetButtonsArvore[permutaY].setLayoutX(x1);
                        vetButtonsArvore[permutaY].setLayoutY(y1);


                        Button aux = vetButtonsArvore[permutaX];
                        vetButtonsArvore[permutaX] = vetButtonsArvore[permutaY];
                        vetButtonsArvore[permutaY] = aux;
                    });

                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }

                return null;
            }
        };

        Thread thread = new Thread(task);
        thread.start();

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private FilaPOS HeapSort(){
        filaCod = new FilaCod();
        filaVar = new FilaVar();
        int pai=-1, F1=-1, F2=-1, maiorF=-1, aux=-1;
        filaCod.addFim("Declaração de variaveis:\n" +
                "int pai, F1, F2, maiorF, aux;", true);
        int TL= vet.length;
        filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
        filaCod.addFim("Definição do tamanho:\n" +
                "int TL= vet.length;",false);
        FilaPOS fila = new FilaPOS(null,null);
        while(TL>1){
            filaCod.addFim("Repetição principal:\n" +
                    "while(TL>1){",false);
            pai=TL/2-1;
            filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
            filaCod.addFim("Primeiro pai é a metade do tamanho:\n" +
                    "pai=TL/2-1;",true);
            while(pai>=0){
                filaCod.addFim("Repetição para encontrar os filhos:\n" +
                        "while(pai>=0){",false);
                F1=2*pai+1;
                filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
                filaCod.addFim("Filho 1:\n" +
                        "F1=2*pai+1;",true);
                F2=F1+1;
                filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
                filaCod.addFim("Filho 2:\n" +
                        "F2=F1+1;",true);
                maiorF=F1;
                filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
                filaCod.addFim("Define maior filho como o 1:\n" +
                        "maiorF=F1",true);
                if(F2<TL && vet[F2]>vet[F1]){
                    filaCod.addFim("Se o filho 2 for maior:\n" +
                            "if(F2<TL && vet[F2]>vet[F1])",false);
                    maiorF=F2;
                    filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
                    filaCod.addFim("Ele é o maior filho:\n" +
                            "maiorF=F2",true);
                }
                if(vet[maiorF]> vet[pai]){
                    filaCod.addFim("Se o maior filho for maior que o pai:\n" +
                            "if(vet[maiorF]> vet[pai]){",false);
                    //move_botoes(pai, maiorF);
                    aux = vet[pai];
                    filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
                    filaCod.addFim("Começa a troca:\n" +
                            "aux = vet[pai];", true);
                    vet[pai] = vet[maiorF];
                    filaCod.addFim("vet[pai] = vet[maiorF];", false);
                    vet[maiorF] = aux;
                    filaCod.addFim("vet[maiorF] = aux;", false);
                    fila.addFim(pai, maiorF);
                }
                pai--;
                filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
                filaCod.addFim("Decrementa para o pai atrás:\n" +
                        "pai--;",true);
            }
            filaCod.addFim("saiu do while(pai>=0) -> }", false);
            //move_botoes(0, TL-1);
            aux = vet[0];
            filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
            filaCod.addFim("Troca a raiz da arvore pois é a maior:\n" +
                    "aux = vet[0];", true);
            vet[0] = vet[TL-1];
            filaCod.addFim("vet[0] = vet[TL-1];", false);
            vet[TL-1] = aux;
            filaCod.addFim("vet[TL-1] = aux;",  false);
            fila.addFim(0, TL-1);
            TL--;
            filaVar.addFim(pai,F1,F2,maiorF,aux,TL);
            filaCod.addFim("Decrementa o TL pois ordenou um:\n" +
                    "TL--;", true);
        }
        filaCod.addFim("Ordenação terminada com o fim do while(TL>1) -> }", false);
        return fila;
    }
}
