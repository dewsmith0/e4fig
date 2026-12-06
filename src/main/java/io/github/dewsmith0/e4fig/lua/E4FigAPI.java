package io.github.dewsmith0.e4fig.lua;

import io.github.dewsmith0.e4fig.E4Fig;
import link.e4mc.QuiclimeSession;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.lua.FiguraLuaRuntime;
import org.figuramc.figura.lua.LuaWhitelist;
import org.figuramc.figura.lua.docs.LuaMethodDoc;
import org.figuramc.figura.lua.docs.LuaMethodOverload;
import org.figuramc.figura.lua.docs.LuaTypeDoc;
import link.e4mc.E4mcClient;


@LuaWhitelist
@LuaTypeDoc(name = "E4FigAPI", value = "e4fig")
public class E4FigAPI {
    public final Avatar avatar;

    public E4FigAPI(FiguraLuaRuntime runtime) {
        this.avatar = runtime.owner;
    }

    @LuaWhitelist
    @LuaMethodDoc(value = "e4fig.get_server_address", overloads = {
            @LuaMethodOverload(returnType = String.class)
    })
    public String getServerAddress() {
        if (E4mcClient.session == null) return null;
        if (!(E4mcClient.session.state.equals(QuiclimeSession.State.STARTED))) return null;
        return E4Fig.domain;
    }

    @LuaWhitelist
    @LuaMethodDoc(value = "e4fig.get_session_state", overloads = {
            @LuaMethodOverload(returnType = String.class)
    })
    public String getSessionState() {
        if (E4mcClient.session == null) return "STOPPED";
        return E4mcClient.session.state.name();
    }
    @Override
    public String toString() {
        return "E4FigAPI";
    }
}
