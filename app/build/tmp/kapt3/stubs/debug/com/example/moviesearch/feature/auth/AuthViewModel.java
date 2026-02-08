package com.example.moviesearch.feature.auth;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017J\u0006\u0010\u0018\u001a\u00020\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0019"}, d2 = {"Lcom/example/moviesearch/feature/auth/AuthViewModel;", "Landroidx/lifecycle/ViewModel;", "login", "Lcom/example/moviesearch/core/domain/usecase/LoginUseCase;", "register", "Lcom/example/moviesearch/core/domain/usecase/RegisterUseCase;", "(Lcom/example/moviesearch/core/domain/usecase/LoginUseCase;Lcom/example/moviesearch/core/domain/usecase/RegisterUseCase;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/moviesearch/feature/auth/AuthUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "consumeSnack", "", "setEmail", "v", "", "setName", "setPassword", "submit", "onDone", "Lkotlin/Function0;", "toggleMode", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AuthViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.usecase.LoginUseCase login = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.usecase.RegisterUseCase register = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.moviesearch.feature.auth.AuthUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.moviesearch.feature.auth.AuthUiState> state = null;
    
    @javax.inject.Inject()
    public AuthViewModel(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.usecase.LoginUseCase login, @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.usecase.RegisterUseCase register) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.moviesearch.feature.auth.AuthUiState> getState() {
        return null;
    }
    
    public final void toggleMode() {
    }
    
    public final void setEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setName(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void submit(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
    
    public final void consumeSnack() {
    }
}