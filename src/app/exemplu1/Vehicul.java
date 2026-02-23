package app.exemplu1;

public class Vehicul {
    private String model;
    private String marca;
    private int locuri;
    private double motor;
    private int greutate;

    public Vehicul(String model, String marca, int locuri, double motor, int greutate) {
        setmodel(model);
        setmarca(marca);
        setlocuri(locuri);
        setmotor(motor);
        setgreutate(greutate);
    }
    public Vehicul(String line){
        String[] props = line.split(",");
        setmodel(props[1]);
        setmarca(props[2]);
        setlocuri(Integer.parseInt(props[3]));
        setmotor(Double.parseDouble(props[4]));
        setgreutate(Integer.parseInt(props[5]));
    }

    @Override
    public String toString() {
        return this.model+","+this.marca+","+this.locuri+","+this.motor+","+this.greutate;
    }

    public String getmodel(){
        return model;
    }
    public void setmodel(String model){
        validateModel(model);
        this.model = model;
    }
    public String getmarca(){
        return marca;
    }
    public void setmarca(String marca){
        validateMarca(marca);
        this.marca = marca;
    }
    public int getlocuri(){
        return locuri;
    }
    public void setlocuri(int locuri){
        validateLocuri(locuri);
        this.locuri = locuri;
    }
    public double getmotor(){
        return motor;
    }
    public void setmotor(double motor){
        validateMotor(motor);
        this.motor = motor;
    }
    public int getgreutate(){
        return greutate;
    }
    public void setgreutate(int greutate){
        validateGreutate(greutate);
        this.greutate = greutate;
    }

    private void validateMarca(String marca){
        if(marca == null){
            throw new IllegalArgumentException("Marca cannot be null");
        }
    }
    private void validateModel(String model){
        if(model==null){
            throw new IllegalArgumentException("Model must not be blank");
        }
    }
    private void validateLocuri(int locuri){
        if(locuri<0){
            throw new IllegalArgumentException("Locuri must be a positive integer");
        }
    }
    private void validateMotor(double motor){
        if(motor<0){
            throw new IllegalArgumentException("Motor must be a positive integer");
        }
    }
    private void validateGreutate(int greutate){
        if(greutate<0){
            throw new IllegalArgumentException("Greutate must be a positive integer");
        }
    }

    public  void  euSuntVehicul(){
        System.out.println("Vehicul");
    }
}
