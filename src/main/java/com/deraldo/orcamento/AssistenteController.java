package com.deraldo.orcamento;

import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class AssistenteController {

    private final ChatClient chatClient;
    private final TranscriptionModel transcricao;
    private final TextToSpeechModel fala;
    private final TransacaoTools tools;

    public AssistenteController(ChatClient.Builder builder,
                                TranscriptionModel transcricao,
                                TextToSpeechModel fala,
                                TransacaoTools tools) {
        this.chatClient = builder.build();
        this.transcricao = transcricao;
        this.fala = fala;
        this.tools = tools;
    }

    @PostMapping(value = "/assistente/voz",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = "audio/mpeg")
    public byte[] conversar(@RequestParam("audio") MultipartFile audio) {
        // 1. Áudio vira texto
        String comando = transcricao.transcribe(audio.getResource());

        // 2. A IA entende o pedido e chama as funções
        String resposta = chatClient.prompt()
                .system("Você é um assistente de orçamento. Responda em português, de forma curta.")
                .user(comando)
                .tools(tools)
                .call()
                .content();

        // 3. A resposta vira áudio
        return fala.call(resposta);
    }
}
