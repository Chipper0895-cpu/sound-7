package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.some_example_name.UI.RTable;

import javax.sound.sampled.LineUnavailableException;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;
    Sounds sound;
    Midi midi;
    Thread Mthread;
    Thread Sthread1;
    Thread Sthread2;
    int frequency;
    int tempnum;
    RTable rTable;

    @Override
    public void create() {
        try {
            sound = new Sounds(440);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
        try {
            midi = new Midi();
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
//        Mthread = new Thread(midi);
        Sthread1 = new Thread(sound);
        midi.setMidiBool(false);
        Mthread = new Thread(midi);
        Mthread.start();
        sound.play();
        Sthread1.start();
        rTable=new RTable(Sthread1);
    }

    @Override
    public void render() {
        rTable.Draw();
        if(Gdx.input.isKeyPressed(Input.Keys.H)){
            sound.play();
            sound.setAmp(.5f);
        }else{
            sound.setAmp(0);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.F)&& !midi.isMidiBool()){
            System.out.println("looping");
            midi.setMidiBool(true);
        }


        if (Mthread.isAlive()&& Gdx.input.isKeyPressed(Input.Keys.ENTER)){
            Mthread.interrupt();
        }
        if ((Gdx.input.isKeyJustPressed(Input.Keys.PAGE_UP))&&sound.getFq()<4200){
            tempnum = (int)Math.round(((12*Math.log(sound.getFq()/27.5))/Math.log(2)));
            sound.setFq(((27.5 * (Math.pow(2, ((tempnum+1) / 12.0))))));

        }
        if ((Gdx.input.isKeyJustPressed(Input.Keys.PAGE_DOWN)&&sound.getFq()>20)){
            tempnum = (int)Math.round(((12*Math.log(sound.getFq()/27.5))/Math.log(2)));
            sound.setFq(((27.5 * (Math.pow(2, ((tempnum-1) / 12.0))))));
        }
    }

    @Override
    public void dispose() {
        sound.stop();
        sound.drain();
        sound.close();
        Sthread1.interrupt();
        Mthread.interrupt();
    }
}
