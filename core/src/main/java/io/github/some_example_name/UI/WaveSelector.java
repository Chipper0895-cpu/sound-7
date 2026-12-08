package io.github.some_example_name.UI;

import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import io.github.some_example_name.Sounds;

public class WaveSelector {
    private Skin skin;
    private String string;
    private TextButton button;
    private Sounds sound;
    private String wave;

    public WaveSelector(Skin Wskin, String text, String wavetype, Sounds sounds) {
        skin = Wskin;
        string = text;
        sound = sounds;
        wave = wavetype;
    }
    public TextButton create(){
        button = new TextButton(string,skin);
        return button;
    }

    public void onChange(Actor actor){
        actor.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button){
                sound.setWave(wave);
                System.out.println(wave);
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button){
            }
        });
    }
}

