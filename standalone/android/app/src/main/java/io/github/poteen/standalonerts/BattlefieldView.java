package io.github.poteen.standalonerts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

/** Procedural, original-art RTS sandbox. No external game data or assets. */
public final class BattlefieldView extends View {
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final List<Unit> units = new ArrayList<>();
    private float cameraX, cameraY, downX, downY, lastX, lastY;
    private boolean dragging;
    private int selected = 0;
    private long lastFrame;
    private int gold = 500;
    private String notice = "Select a blue squad, then tap the ground to move";

    private static final class Unit {
        float x, y, tx, ty;
        int team;
        boolean selected;
        Unit(float x, float y, int team) { this.x=x; this.y=y; this.tx=x; this.ty=y; this.team=team; }
    }

    public BattlefieldView(Context context) {
        super(context);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        units.add(new Unit(350, 360, 0));
        units.add(new Unit(405, 390, 0));
        units.add(new Unit(300, 415, 0));
        units.add(new Unit(1120, 560, 1));
        units.add(new Unit(1180, 600, 1));
        units.add(new Unit(1080, 630, 1));
        units.get(0).selected = true;
        lastFrame = System.nanoTime();
    }

    private void color(int c) { p.setColor(c); p.setStyle(Paint.Style.FILL); p.setStrokeWidth(1); }
    private void text(Canvas c, String s, float x, float y, float size, int col) {
        color(col); p.setTextSize(size); p.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD)); c.drawText(s,x,y,p);
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float w=getWidth(), h=getHeight();
        long now=System.nanoTime();
        float dt=Math.min(0.05f,(now-lastFrame)/1_000_000_000f); lastFrame=now;
        update(dt);
        canvas.drawColor(Color.rgb(23,38,34));

        canvas.save();
        canvas.translate(-cameraX,-cameraY);
        drawTerrain(canvas,w,h);
        drawBuildings(canvas);
        for (Unit u:units) drawUnit(canvas,u);
        canvas.restore();

        drawHud(canvas,w,h);
        postInvalidateDelayed(16);
    }

    private void update(float dt) {
        for(Unit u:units) {
            float dx=u.tx-u.x, dy=u.ty-u.y, d=(float)Math.hypot(dx,dy);
            if(d>2) { float step=Math.min(d,100*dt); u.x+=dx/d*step; u.y+=dy/d*step; }
        }
    }

    private void drawTerrain(Canvas c,float w,float h) {
        color(Color.rgb(64,91,61)); c.drawRect(-500,-400,2200,1500,p);
        color(Color.rgb(75,105,66));
        for(int y=-300;y<1500;y+=96) for(int x=-400;x<2200;x+=96) {
            p.setAlpha(((x/96+y/96)&1)==0?35:15); c.drawRect(x,y,x+94,y+94,p);
        }
        p.setAlpha(255);
        color(Color.rgb(73,112,125)); c.drawOval(new RectF(700,80,900,1200),p);
        color(Color.rgb(91,128,137)); c.drawOval(new RectF(720,80,890,1200),p);
        color(Color.rgb(51,76,51));
        for(int i=0;i<22;i++) {
            float x=80+(i*173)%1800, y=80+(i*97)%1000;
            if(x>680&&x<920) continue;
            c.drawCircle(x,y,20,p); c.drawCircle(x-9,y+7,13,p);
        }
        text(c,"THE GREENMARCH",70,70,22,Color.argb(150,255,255,255));
    }

    private void drawBuildings(Canvas c) {
        drawFort(c,230,220,0,"KEEP");
        drawFort(c,1420,770,1,"RAIDER CAMP");
        color(Color.rgb(185,151,91)); c.drawRect(180,500,270,570,p);
        color(Color.rgb(91,63,43)); c.drawRect(190,510,260,560,p);
        text(c,"BARRACKS",175,590,15,Color.WHITE);
        color(Color.rgb(185,151,91)); c.drawRect(1370,390,1460,460,p);
        color(Color.rgb(91,63,43)); c.drawRect(1380,400,1450,450,p);
    }

    private void drawFort(Canvas c,float x,float y,int team,String label) {
        color(team==0?Color.rgb(75,118,151):Color.rgb(145,78,62));
        c.drawRoundRect(new RectF(x,y,x+150,y+115),10,10,p);
        color(Color.rgb(166,151,119)); c.drawRect(x+18,y-28,x+48,y+25,p); c.drawRect(x+102,y-28,x+132,y+25,p);
        color(Color.rgb(58,48,39)); c.drawRect(x+57,y+55,x+93,y+115,p);
        text(c,label,x-2,y+140,16,Color.WHITE);
    }

    private void drawUnit(Canvas c,Unit u) {
        color(Color.argb(75,0,0,0)); c.drawOval(new RectF(u.x-20,u.y+9,u.x+20,u.y+20),p);
        color(u.team==0?Color.rgb(62,157,224):Color.rgb(206,83,65));
        c.drawCircle(u.x,u.y,15,p);
        color(Color.rgb(224,211,176)); c.drawCircle(u.x,u.y-4,7,p);
        color(Color.rgb(48,43,37)); c.drawRect(u.x-5,u.y+3,u.x+5,u.y+15,p);
        if(u.selected) {
            p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(3); p.setColor(Color.rgb(255,226,102));
            c.drawCircle(u.x,u.y,23,p); p.setStyle(Paint.Style.FILL);
        }
    }

    private void drawHud(Canvas c,float w,float h) {
        color(Color.argb(225,19,27,31)); c.drawRect(0,0,w,74,p);
        text(c,"GREENMARCH",22,30,20,Color.WHITE);
        text(c,"GOLD  "+gold+"     POPULATION  "+(units.size())+"/30",22,56,15,Color.rgb(238,204,126));
        float panelH=104;
        color(Color.argb(235,19,27,31)); c.drawRect(0,h-panelH,w,h,p);
        text(c,notice,20,h-75,15,Color.rgb(225,231,222));
        float bx=w-190, by=h-84;
        color(Color.rgb(71,105,78)); c.drawRoundRect(new RectF(bx,by,w-18,h-20),12,12,p);
        text(c,"TRAIN SQUAD",bx+18,by+29,15,Color.WHITE);
        text(c,"100 GOLD",bx+18,by+52,13,Color.rgb(238,204,126));
        text(c,"Prototype 0.1  •  Original assets",20,h-18,11,Color.rgb(156,172,157));
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        float x=e.getX(), y=e.getY();
        if(e.getAction()==MotionEvent.ACTION_DOWN) { downX=x; downY=y; lastX=x; lastY=y; dragging=false; return true; }
        if(e.getAction()==MotionEvent.ACTION_MOVE) {
            if(Math.hypot(x-downX,y-downY)>12 && downY>76 && downY<getHeight()-104) {
                dragging=true; cameraX-=x-lastX; cameraY-=y-lastY;
                cameraX=Math.max(0,Math.min(1250,cameraX)); cameraY=Math.max(0,Math.min(600,cameraY));
            }
            lastX=x; lastY=y; invalidate(); return true;
        }
        if(e.getAction()==MotionEvent.ACTION_UP) {
            if(!dragging && y>getHeight()-104 && x>getWidth()-210) {
                if(gold>=100) { gold-=100; units.add(new Unit(320,470,0)); units.get(units.size()-1).selected=true; notice="New squad trained. Select it and issue an order."; }
                else notice="Not enough gold to train a squad.";
            } else if(!dragging && y>76 && y<getHeight()-104) {
                float wx=x+cameraX, wy=y+cameraY;
                Unit hit=null;
                for(Unit u:units) if(u.team==0 && Math.hypot(u.x-wx,u.y-wy)<30) { hit=u; break; }
                if(hit!=null) {
                    for(Unit u:units) u.selected=false;
                    hit.selected=true; selected=units.indexOf(hit); notice="Squad selected. Tap an open area to move.";
                } else {
                    int n=0; for(Unit u:units) if(u.team==0 && u.selected) { u.tx=wx+(n%2)*28; u.ty=wy+(n/2)*28; n++; }
                    notice=n>0?"Move order issued.":"Select a friendly squad first.";
                }
            }
            invalidate(); return true;
        }
        return true;
    }
}
