public class Signal {
    private float[] rawsignal;
    
    public Signal(float[] rawsignal) {
        this.rawsignal = rawsignal;
    }

    public int getLength() {
        return this.rawsignal.length;
    }

    public double getSampFreq(double siglength) {
        
        return this.rawsignal.length/siglength;
    }

    public Signal normalizeSignal() {
        float max = rawsignal[0];
        int maxidx = 0;
        float min = rawsignal[0];
        int minidx = 0;
        for(int i = 1; i < this.rawsignal.length; i++) {
            float val = this.rawsignal[i];
            
            if(val > max) {
                max = this.rawsignal[i];
                maxidx = i;
            } 
            if(val < min) {
                min = this.rawsignal[i];
                minidx = i;
            }
        }

        float[] newSignal = new float[this.rawsignal.length];
        for(int i = 0; i < newSignal.length; i++) {
            float signorm = 2.0f * ((this.rawsignal[i] - min) / (max - min)) - 1.0f;
            newSignal[i] = signorm;
        }


        return new Signal(newSignal);
    }

    public String toString() {
        StringBuilder sb
            = new StringBuilder("");
        for(int i=0; i<this.rawsignal.length; i++) {
            sb.append(this.rawsignal[i]);
            sb.append(" ");
        }
        return sb.toString();
    }


    public static void main(String[] args) {
        System.out.println("test");
        float[] generatedSignal = new float[64];
        for (int i = 0; i < generatedSignal.length; i++) {
            float wave = (float) Math.sin(i * 0.2) * 10.0f;
            float step = (i >= 28 && i <= 34) ? 20.0f : 0.0f; // Step function
            generatedSignal[i] = wave + step;
        }

        Signal newsignal = new Signal(generatedSignal);
        System.out.println(newsignal.toString());
        System.out.println(newsignal.getSampFreq(128));
        Signal normSignal = newsignal.normalizeSignal();
        System.out.println(normSignal.toString());
    }
}