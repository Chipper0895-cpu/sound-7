package io.github.some_example_name.UI;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class WhitePushButton{
    private Skin skin;
    private int num;
    public WhitePushButton(Skin Wskin, int num) {
        skin = Wskin;
        this.num = num;
    }
    public Button create(){
        Button button = new Button(skin);
       button.addListener(new ChangeListener() {
           @Override
           public void changed(ChangeEvent event, Actor actor) {
               System.out.println(num+1);
           }
       });
        return button;
    }
}
