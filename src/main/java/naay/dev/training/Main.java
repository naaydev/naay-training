package naay.dev.training;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    public static Main instance;
    
    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("NaayTraining ativado!");
    }
    
    @Override
    public void onDisable() {
        getLogger().info("NaayTraining desativado.");
    }
}