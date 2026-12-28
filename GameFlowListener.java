/** Komandanın qalan hissəsi bu metodlarla UI-dan xəbər alır. */
public interface GameFlowListener {
    void onNewGame();               // HP və sualları sıfırlayın, döyüşü başladın
    void onPause(boolean paused);   // oyun döngüsünü dayandırın / davam etdirin
}
