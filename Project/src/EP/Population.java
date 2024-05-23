package EP;

import java.util.ArrayList;

public class Population {

    private ArrayList<Individual> individuals;
    private int n_ind;
    private int m;
    private int n;
    private int t_min;

    public Population(int n_ind,int m, int n){
        this.m = m;
        this.n = n;
        this.n_ind = n_ind;
        this.individuals = new ArrayList<Individual>();
    }
    
    public void addIndividual(Individual ind){
        this.individuals.add(ind);
        this.n_ind++;
    }
    public void removeIndividual(Individual ind){
        this.individuals.remove(ind);
        this.n_ind--;
    }

    public void reproduce(Individual ind){
        
        //List<Distribuition> distribuitions = this.population.getDistribuitions();
        List<Distribuition> newDistribuitions = new ArrayList<>(ind.getDistribuitions());
        int changes = (int) Math.floor((1 - ind.getFitness())*m);
        Random random = new Random();

        List<Integer> removedSystems = new ArrayList<>();
        List<Integer> removedFromPatrols = new ArrayList<>();

        for (int i = 0; i < numToRemove; i++) {
            // Generate random system to remove
            int p = random.nextInt(this.m);
            int k = -1;
            outerloop:
            for(Distribuition d : newDistribuitions){
                k++;
                for(int j : d.planetarySystems){
                    if(j == p){
                        // Save the removed system and its original patrol
                        removedSystems.add(j);
                        removedFromPatrols.add(k);
                        // Remove the system from the list
                        d.planetarySystems.remove(j);
                        break outerloop;
                    }
                }
            }
        }

        ind.distribuitions = newDistribuitions;

        for (int removedSystem : removedSystems) {
            // Ensure we don't place it back in its original patrol
            int r = random.nextInt(this.n-1);
            if(r >= removedFromPatrols.get(removedSystems.indexOf(removedSystem))){
                r++;
            }
            ind.distribuitions.get(r).planetarySystems.add(removedSystem);
            
        }

        // new mutate
        ind.setTz();
        ind.calculateFitness(this.t_min);
        


        /*
        for(int i = 0; i < changes; i++){
            Random random = new Random();
            int p = random.nextInt(m);
            int j = -1;
            //see which distriuition has r and remove from distribuition
            outerloop:
            for(Distribuition d : newDistribuitions){
                j++;
                for(int i : d.planetarySystems){
                    if(d.planetarySystems.get(i) == p){
                        d.planetarySystems.remove(i);
                        break outerloop;
                    }
                }
            }
            // add to new distribuition --> newDistribuition
            int r = random.nextInt(n-1);
            if(r >= j){
                r++;
            }
            newDistribuitions.get(r).planetarySystems.add(p);
        }*/

        Individual newIndividual = ind.reproduce(this.m);
        this.addIndividual(newIndividual);
    }

    public void mutate(Individual ind){
        
        //List<Distribuition> distribuitions = this.population.getDistribuitions();
        List<Distribuition> newDistribuitions = new ArrayList<>(ind.getDistribuitions());
        //generate r = random 1--m
        Random random = new Random();
        int p = random.nextInt(getM());
        int j = -1;
        //see which distriuition has r and remove from distribuition
        outerloop:
        for(Distribuition d : newDistribuitions){
            j++;
            for(int i : d.planetarySystems){
                if(i == p){
                    d.planetarySystems.remove(i);
                    break outerloop;
                }
            }
        }
        // add to new distribuition --> newDistribuition
        int r = random.nextInt(this.n-1);
        if(r >= j){
            r++;
        }
        newDistribuitions.get(r).planetarySystems.add(p);

        // this.individual.distirbuition = newDistribuition
        ind.setDistribuitions(newDistribuitions);
        // new mutate
        ind.setTz();
        ind.calculateFitness(this.t_min);
    }
}
