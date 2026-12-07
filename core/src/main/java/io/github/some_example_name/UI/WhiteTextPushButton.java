package io.github.some_example_name.UI;

import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import io.github.some_example_name.Sounds;
import org.w3c.dom.Text;

import javax.sound.sampled.LineUnavailableException;

public class WhiteTextPushButton{
    private Skin skin;
    private int num;
    private Sounds sounds;
    private boolean pressed = false;
    private String string;
    public WhiteTextPushButton(Skin Wskin, int num, String text) {
        skin = Wskin;
        this.num = num;
        string = text;
    }
    public TextButton create(){
        try{
            sounds = new Sounds(440);
            sounds.setAmp(.5f);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
        TextButton button = new TextButton(string,skin);
        onChange(button, () -> sounds.setFq(27.5 * Math.pow(2, (num+1) / 12.0)));
        return button;
    }

    public void onChange(Actor actor, Runnable runnable){
        actor.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button){
                sounds.setAmp(.5f);
                sounds.play();
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button){
                System.out.println("not held " + num);
            }
        });
    }
}
