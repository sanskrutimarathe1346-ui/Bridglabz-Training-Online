class engine
{
    String engineModel;
    int thrust;

    engine(String em,int tt)
    {
        this.engineModel=em;
        this.thrust=tt;
    }
}

class aircraft
{
    String tail_no;
    String air_model;
   engine port;
   engine stdb;

   aircraft(String tn,String am,engine port,engine stdb)
   {
       this.tail_no=tn;
       this.air_model=am;
       this.port=port;
       this.stdb=stdb;
   }

   void display()
   {
       int total=port.thrust + stdb.thrust;

       System.out.println("["+tail_no+"-"+air_model+"] "
               +"PORT ("+port.engineModel +") + "
               + "STDB ("+ stdb.engineModel +") -> "
       +"Combined Thrust: "+ total +" kN");
   }

}
public class p4_Twin_Engine_Aircraft {
    public static void main(String[] args) {
        engine e1=new engine("LEAP-1B",130);
        engine e2=new engine("LEAP-1B",130);

        aircraft a1=new aircraft("[VT-AXB","B737-MAX",e1,e2);
        a1.display();

    }
}