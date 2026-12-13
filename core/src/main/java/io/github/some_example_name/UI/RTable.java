package io.github.some_example_name.UI;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import io.github.some_example_name.Sounds;

public class RTable {
    private Table root;
    private Stage stage;
    private Skin Cskin;
    private Skin Sskin;
    private Button button;
    private TextButton textButton;
    private WhitePushButton whitePushButton;
    private WaveSelector waveSelector;
    private WhitePianoNote whitePianoNote;
    private BlackPianoNote blackPianoNote;
    private String[] Icanthearthenotes = {"C","D","E","F","G","A","B",};
    private String[] Icanthearthesharps = {"C#","D#","F#","G#","A#"};
    private Table IToptable;
    private Table BToptable;
    private Table Middletable;
    private Table Bottomtable;
    private Group blackkeys;
    private Stack stack;
    private int blackNoteIndex;
    private int whiteNoteIndex;
    private int[] whiteSemitones = {0, 2, 4, 5, 7, 9, 11};
    private int[] blackSemitones = {1, 3, 6, 8, 10};
    private int[] pos = {1,2,4,5,6,8,9,11,12,13,15,16,18,19,20};
    private int octave;
    private Sounds sounds;
    private float width;


    public RTable(Thread thread, Sounds sounds) {
        this.sounds = sounds;
        //skins white - Cskin black - Sskin
        Sskin = new Skin(Gdx.files.internal("skins/ShadeUI/uiskin.json"));
        Cskin = new Skin(Gdx.files.internal("skins/ChillUI/clean-crispy-ui.json"));


        //stage and root table setup
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        BToptable = new Table();
        IToptable = new Table();
        Middletable = new Table();
        Bottomtable = new Table();
        stack = new Stack();
        blackkeys = new Group();
        stack.add(Bottomtable);
        stack.add(blackkeys);
        root.add(BToptable).height(15).growX().row();
        root.add(IToptable).height(255).growX().row();
        root.add(Middletable).height(540).growX().row();
        root.add(stack).height(270).growX().row();

        //debug view
//        root.setDebug(true, true);
//        Toptable.setDebug(true, true);
//        Middletable.setDebug(true, true);
//        Bottomtable.setDebug(true, true);

        // image order Sine -> Square -> Triangle -> Saw
//        for(int i=0; i<4; i++) {
//            switch (i) {
//                case (0):
//                    IToptable.add(new Image(new Texture(Gdx.files.internal("Images/Sine.png")))).width(480).height(255).grow();
//                    break;
//                case (1):
//                    IToptable.add(new Image(new Texture(Gdx.files.internal("Images/Square.png")))).width(480).height(255).grow();
//                    break;
//                case (2):
//                    IToptable.add(new Image(new Texture(Gdx.files.internal("Images/Triangle.png")))).width(480).height(255).grow();
//                    break;
//                case (3):
//                    IToptable.add(new Image(new Texture(Gdx.files.internal("Images/Saw.png")))).width(480).height(255).grow();
//                    break;
//            }
//        }

        //switcher
        for(int i=0; i<4; i++){
            switch (i){
                case 0:
                    textButton = (waveSelector =new WaveSelector(Sskin,"sine","sine",sounds)).create();
                    waveSelector.onChange(textButton);
                    BToptable.add(textButton).grow();
                    break;
                case 1:
                    textButton = (waveSelector =new WaveSelector(Sskin,"square","square",sounds)).create();
                    waveSelector.onChange(textButton);
                    BToptable.add(textButton).grow();
                    break;
                case 2:
                    textButton = (waveSelector =new WaveSelector(Sskin,"triangle","triangle",sounds)).create();
                    waveSelector.onChange(textButton);
                    BToptable.add(textButton).grow();
                    break;
                case 3:
                    textButton = (waveSelector =new WaveSelector(Sskin,"saw","saw",sounds)).create();
                    waveSelector.onChange(textButton);
                    BToptable.add(textButton).grow();
                    break;
            }
        }

        // white buttons
        width = stage.getViewport().getWorldWidth() / 22f;

        //REMOVE THIS LATER replace with octave selector
        octave =2;

        //piano
        for (int i = 0; i < 22; i++) {
            // White buttons
            whiteNoteIndex = (i / 7) * 12 + whiteSemitones[i % 7];
            textButton = (whitePianoNote = new WhitePianoNote(Cskin, (whiteNoteIndex+(12*octave)), (Icanthearthenotes[i % 7]), sounds)).create();
            textButton.getLabel().setFontScale(2);
            textButton.getLabel().setAlignment(Align.bottom);
            whitePianoNote.onChange(textButton);
            Bottomtable.add(textButton).grow();

            // Black buttons
            if (i < pos.length) {
                blackNoteIndex = (i / 5) * 12 + blackSemitones[i % 5];
                textButton = (blackPianoNote = new BlackPianoNote(Sskin, (blackNoteIndex+(12*octave)), (Icanthearthesharps[i % 5]), sounds)).create();
                textButton.getLabel().setFontScale(2);
                textButton.getLabel().setAlignment(Align.bottom);
                blackPianoNote.onChange(textButton);
                float x = (pos[i] * width) - ((width * 0.6f) / 2f);
                textButton.setBounds(x, 90, width * 0.6f, 180);

                blackkeys.addActor(textButton);
            }
        }

        blackkeys.setTouchable(Touchable.childrenOnly);
    }

        public void Draw() {
        Gdx.gl.glClearColor(.1f, .1f, .1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
    }



}
