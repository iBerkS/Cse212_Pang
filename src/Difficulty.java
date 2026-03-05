//internetten buldugum guzel semboller belki kullanirim: ■ □ ▢ ▣ ▬ ▭ ▯ ▮ ♥ ∞ ♡
public enum Difficulty
{   PEACEFUL("Peaceful □□□ (DEBUG)" , 999 , 0 , 1.0),
    NOVICE("Novice ■□□" , 5 , 500 , 1.0),
    INTERMEDIATE("Intermediate ■■□" , 3 , 350 , 1.2),
    ADVANCED("Advanced ■■■" , 1 , 250 , 1.5);


    private final String displayDiff;
    private final int initialLives;
    private final int shotCooldownMillis;
    private final double bubbleSpeedMultiplier;

    Difficulty(String displayDiff , int initialLives , int shotCooldownMillis , double bubbleSpeedMultiplier){
        this.displayDiff = displayDiff;
        this.initialLives = initialLives;
        this.shotCooldownMillis = shotCooldownMillis;
        this.bubbleSpeedMultiplier = bubbleSpeedMultiplier;
    }
    public String toString(){
        return displayDiff;
    }
    public String getDisplayDiff(){
        return displayDiff;
    }
    public int getInitialLives(){
        return initialLives;
    }
    public int getShotCooldownMillis(){
        return shotCooldownMillis;
    }
    public double getBubbleSpeedMultiplier(){
        return bubbleSpeedMultiplier;
    }

}
