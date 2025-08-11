/// <reference types="vite/client" />

interface ImportMetaEnv {
    readonly VITE_API_UTL: string;
}

interface ImportMeta {
    readonly env: ImportMetaEnv;
}
