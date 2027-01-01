package hadur117.core.move;
import hadur117.core.model.*;import java.awt.geom.Point2D;import java.util.*;import org.junit.jupiter.api.Test;
class GlideFuzzTest {
  static RobotState at(double x,double y,double h,double v,long t){return RobotState.newBuilder().setLocation(new Point2D.Double(x,y)).setHeading(h).setVelocity(v).setTime(t).build();}
  @Test void fuzz(){
    Random r=new Random(5);long T=0,K=0,B=0,C2=0;int hard=0,late=0,n=400;long firsts=0;
    for(int i=0;i<n;i++){
      RobotState me=at(18+r.nextDouble()*764,18+r.nextDouble()*564,r.nextDouble()*6.28,0,31);
      Point2D.Double E;do{E=new Point2D.Double(18+r.nextDouble()*764,18+r.nextDouble()*564);}while(E.distance(me.location)<230);
      WallGlide g=new WallGlide(800,600);PathMover m=new PathMover(PlanPublishTest.FIELD,PlanPublishTest.PREDICTOR);
      MoveController mc=PlanPublishTest.moveController();mc.setCrowd(true);
      RobotState en=at(E.x,E.y,0,0,31);int cool=30,first=-1;StringBuilder log=new StringBuilder();boolean bad=false;
      for(int t=0;t<140;t++){
        if(!g.engage(me,100,E))break;
        if(r.nextInt(16)==0){Wave w=new Wave("a",E,me.location,0,me.time-1,1.95,Angles(E,me.location),me.velocity,1,PlanPublishTest.FIELD,PlanPublishTest.PREDICTOR);
          w.setAccel(0).setDistance(E.distance(me.location)).setVchangeTime(10).setTargetEnergy(100).setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);w.setWallDistances();w.firingWave=true;mc.addWave(w);}
        BotOrders.Builder o=BotOrders.builder();boolean fire=cool<=0&&g.canTouch(me);
        if(fire){g.touch(o,me,m,mc);if(first<0)first=t;cool=16;}else {long q=System.nanoTime();g.move(o,me,Math.max(0,cool),m,mc,en);q=System.nanoTime()-q;if(i>200){T+=q;K++;if(q>1000000)B++;if(q>2000000)C2++;}}
        BotOrders b=o.build();double most=Math.toRadians(10-.75*Math.abs(me.velocity)),h=me.heading+Math.max(-most,Math.min(most,b.bodyTurn())),v=WallGlide.speed(me.velocity,Math.signum(b.ahead())*b.maxVelocity());
        double x=me.location.x+Math.sin(h)*v,y=me.location.y+Math.cos(h)*v,cx=Math.max(18,Math.min(782,x)),cy=Math.max(18,Math.min(582,y));
        log.append(String.format("%d %.1f %.2f h%.2f v%.1f%n",t,me.location.x,me.location.y,me.heading,me.velocity));
        if((cx!=x||cy!=y)){if(!fire&&!bad){bad=true;hard++;if(hard<=3){String[] L=log.toString().split("\n");System.out.println("FZ hard "+i+" v"+v+" E"+E+"\nFZ "+String.join("\nFZ ",Arrays.copyOfRange(L,Math.max(0,L.length-14),L.length)));}}v=0;}
        me=at(cx,cy,h,v,me.time+1);cool--;}
      if(first<0||first>70){late++;if(late<=60)System.out.print(" "+first);if(late==2||late==5||late==8||late==11){String[] L=log.toString().split("\n");System.out.println("\nFZ late "+i+" E"+E);for(int q=0;q<L.length;q+=5)System.out.println("FZ "+L[q]);}}firsts+=first<0?140:first;}
    System.out.println("FZ us "+T/K/1000+" >1ms "+B+" >2ms "+C2+" of "+K);System.out.println("FZ hard "+hard+" late "+late+" of "+n+" mean first "+firsts/n);}
  static double Angles(Point2D.Double a,Point2D.Double b){double x=Math.atan2(b.x-a.x,b.y-a.y);return x<0?x+2*Math.PI:x;}
}
