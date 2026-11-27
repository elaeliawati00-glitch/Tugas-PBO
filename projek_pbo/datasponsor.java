package projek_pbo;

    public class datasponsor {
        private String namasponsor = "";
        private String bentukkerjasama ="";
        private String ditawarkan ="";
        // Constructor
        public datasponsor(String namasponsor, String bentukkerjasama, String ditawarkan){
            this.namasponsor = namasponsor;
            this.bentukkerjasama = bentukkerjasama;
            this.ditawarkan = ditawarkan;
        }

        //geter 
        public String getnamasponsor(){
            return namasponsor;
        }
        public String getbentukkerjasama(){
            return bentukkerjasama;
        }
        public String getditawarkan(){
            return ditawarkan;
        }

        //seter
        public void setnamasponsor(String namasponsor){
            this.namasponsor = namasponsor;
        }
        public void setbentukkerjasama(String bentukkerjasama){
            this.bentukkerjasama = bentukkerjasama;
        }
        public void ditawarkan(String ditawarkan){
            this.ditawarkan =ditawarkan;
        }

        void getsponsor(){
        System.out.println("Nama Sponsor :" + namasponsor);
        System.out.println("Bentuk Kerjasama :" +bentukkerjasama);
        System.out.println("Yang ditawarkan :" + ditawarkan);
  
       }
}
    
