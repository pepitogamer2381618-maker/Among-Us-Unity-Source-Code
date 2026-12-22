using UnityEngine;

namespace ChatGPTAmongUsTools
{
    /// <summary>
    /// Local-only debug overlay scaffold.
    /// Displays diagnostic information and does not interact with Among Us gameplay,
    /// networking, matchmaking, player state, or other clients.
    /// Add this component to a GameObject in a Unity test project to preview it.
    /// </summary>
    public sealed class ChatGPTDebugOverlay : MonoBehaviour
    {
        [SerializeField] private bool visible = true;
        [SerializeField] private KeyCode toggleKey = KeyCode.F8;

        private float deltaTime;

        private void Update()
        {
            deltaTime += (Time.unscaledDeltaTime - deltaTime) * 0.1f;

            if (Input.GetKeyDown(toggleKey))
                visible = !visible;
        }

        private void OnGUI()
        {
            if (!visible)
                return;

            const int width = 250;
            const int height = 94;

            GUI.Box(new Rect(12, 12, width, height), "ChatGPT Tools • Local Debug");

            float fps = deltaTime > 0f ? 1f / deltaTime : 0f;
            GUI.Label(new Rect(24, 42, width - 24, 20), $"FPS: {fps:0}");
            GUI.Label(new Rect(24, 64, width - 24, 20), $"Unity: {Application.unityVersion}");
            GUI.Label(new Rect(24, 86, width - 24, 20), "Local overlay only");
        }
    }
}
