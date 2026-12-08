package io.github.some_example_name.UI;

import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import io.github.some_example_name.Sounds;

public class WhitePianoNote {
    private Skin skin;
    private int num;
    private Sounds sounds;
    private boolean pressed = false;
    private String string;
    private TextButton button;

    public WhitePianoNote(Skin Wskin, int num, String text, Sounds sounds) {
        skin = Wskin;
        this.num = num;
        string = text;
        this.sounds=sounds;
    }
    public TextButton create(){
        button = new TextButton(string,skin);
        return button;
    }


    public void onChange(Actor actor){
        actor.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button){
                sounds.setFq(27.5*Math.pow(2,(num+3)/12f));
                sounds.play();
                sounds.setAmp(.5f);
                System.out.println(sounds.getFq());
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button){
                sounds.setAmp(0f);
            }
        });
    }
}
