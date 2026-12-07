package io.github.some_example_name.UI;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.some_example_name.Sounds;

import javax.sound.sampled.LineUnavailableException;
import java.awt.*;

public class RTable {
    private Table root;
    private Stage stage;
    private Skin Cskin;
    private Skin Sskin;
    private Button button;
    private TextButton textButton;
    private WhitePushButton whitePushButton;
    private WhiteTextPushButton whiteTextPushButton;
    private String[] Icanthearthenotes = {"C","D","E","F","G","A","B",};
    private String[] Icanthearthesharps = {"C#","D#"," ","F#","G#","A#"," ",};
    private Table Toptable;
    private Table Middletable;
    private Table Bottomtable;


    public RTable(Thread thread) {
        //skins white - Cskin black - Sskin
        Sskin = new Skin(Gdx.files.internal("skins/ShadeUI/uiskin.json"));
        Cskin = new Skin(Gdx.files.internal("skins/ChillUI/clean-crispy-ui.json"));


        //stage and root table setup
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Toptable = new Table();
        Middletable = new Table();
        Bottomtable= new Table();
        root.add(Toptable).height(270).growX().row();
        root.add(Middletable).height(540).growX().row();
        root.add(Bottomtable).height(270).growX().row();



        //debug view
//        root.setDebug(true, true);
//        Toptable.setDebug(true, true);
//        Middletable.setDebug(true, true);
//        Bottomtable.setDebug(true, true);

        //buttons
        for (int i=0; i<22;i++) {
            textButton = (whiteTextPushButton = new WhiteTextPushButton(Cskin,i,(Icanthearthenotes[i%7]))).create();
            textButton.getLabel().setFontScale(2);
            textButton.getLabel().setAlignment(Align.bottom);
            Bottomtable.add(textButton).grow();

        }



    }

    public void Draw() {
        Gdx.gl.glClearColor(.1f, .1f, .1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
    }



}
