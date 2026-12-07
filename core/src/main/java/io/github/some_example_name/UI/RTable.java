package io.github.some_example_name.UI;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.some_example_name.Sounds;

import javax.sound.sampled.LineUnavailableException;

public class RTable {
    private Table root;
    private Stage stage;
    private Skin Cskin;
    private Skin Sskin;
    private Button button;
    private TextButton textButton;
    private WhitePushButton whitePushButton;
    private Table table;


    public RTable(Thread thread) {
        //skins white - Cskin black - Sskin
        Sskin = new Skin(Gdx.files.internal("skins/ShadeUI/uiskin.json"));
        Cskin = new Skin(Gdx.files.internal("skins/ChillUI/clean-crispy-ui.json"));


        //stage and table setup
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        root = new Table();
        root.setFillParent(true);
        stage.addActor(root);
        table= new Table();
        button = (whitePushButton = new WhitePushButton(Cskin,100)).create();
        root.add(button).fillX().growX();
        root.row();
        root.add(table).grow();
        root.setDebug(true, true);
        table.setDebug(true, true);

        //buttons
        for (int i=0; i<22;i++) {
            button = (whitePushButton = new WhitePushButton(Cskin,i)).create();
            table.add(button).growX();
        }
    }

    public void Draw() {
        Gdx.gl.glClearColor(.1f, .1f, .1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
    }



}
