package io.github.some_example_name.UI;

import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.github.some_example_name.Sounds;

import javax.sound.sampled.LineUnavailableException;

public class WhitePushButton{
    private Skin skin;
    private int num;
    private Sounds sounds;
    private boolean pressed = false;
    public WhitePushButton(Skin Wskin, int num) {
        skin = Wskin;
        this.num = num;
    }
    public Button create(){
        try{
            sounds = new Sounds(440);
            sounds.setAmp(.5f);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
        Button button = new Button(skin);
        onChange(button, () -> System.out.println("hi"));
        return button;
    }

    public void onChange(Actor actor, Runnable runnable){
        actor.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button){
                System.out.println("held "+ num);
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button){
                System.out.println("not held " + num);
            }
        });
    }
}
