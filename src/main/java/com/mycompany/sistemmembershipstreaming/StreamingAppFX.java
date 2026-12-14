package com.mycompany.sistemmembershipstreaming;

import com.mycompany.sistemmembershipstreaming.controller.MembershipController;
import com.mycompany.sistemmembershipstreaming.model.LayananStreaming;
import com.mycompany.sistemmembershipstreaming.service.LogAktivitas;
import com.mycompany.sistemmembershipstreaming.service.PenyimpananData;
import com.mycompany.sistemmembershipstreaming.view.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

public class StreamingAppFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        LayananStreaming model = new LayananStreaming("StreamFlix Nusantara");
        MainView view = new MainView(primaryStage);
        MembershipController controller = new MembershipController(model, view, new PenyimpananData(), new LogAktivitas());

        controller.mulai();
        view.tampilkan();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
