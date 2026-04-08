// vite.config.js
import { defineConfig, loadEnv } from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/vite@4.3.9_@types+node@25.0.10_sass@1.59.3_stylus@0.57.0/node_modules/vite/dist/node/index.js";
import vue from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/@vitejs+plugin-vue@4.1.0_vi_b931758c38446358b01ab92c0ca1f8d1/node_modules/@vitejs/plugin-vue/dist/index.mjs";
import path from "path";
import AutoImport from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/unplugin-auto-import@0.15.1_fd190c6ee46451c3c605e05f5e0a7f50/node_modules/unplugin-auto-import/dist/vite.js";
import Components from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/unplugin-vue-components@0.2_8ab08e76ba845c3ffbf17474cc056595/node_modules/unplugin-vue-components/dist/vite.mjs";
import { ElementPlusResolver } from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/unplugin-vue-components@0.2_8ab08e76ba845c3ffbf17474cc056595/node_modules/unplugin-vue-components/dist/resolvers.mjs";
import { createSvgIconsPlugin } from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/vite-plugin-svg-icons@2.0.1_64e51ef331f08353cc43e624d0d0a3b3/node_modules/vite-plugin-svg-icons/dist/index.mjs";
import viteCompression from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/vite-plugin-compression@0.5_c85bb2edd0c51f81d660d2cb2b850397/node_modules/vite-plugin-compression/dist/index.mjs";
import eslintPlugin from "file:///C:/Users/%E9%BB%84/Desktop/mall/mall4v-master/mall4v-master/node_modules/.pnpm/vite-plugin-eslint@1.8.1_es_7d3fc3982754898b40dbda105cd2b735/node_modules/vite-plugin-eslint/dist/index.mjs";
var __vite_injected_original_dirname = "C:\\Users\\\u9EC4\\Desktop\\mall\\mall4v-master\\mall4v-master";
var vite_config_default = defineConfig(({ command }) => {
  return {
    plugins: [
      vue(),
      createSvgIconsPlugin({
        iconDirs: [path.resolve(process.cwd(), "src/icons/svg")],
        symbolId: "icon-[dir]-[name]"
      }),
      // 自动引入内容
      AutoImport({
        imports: [
          "vue",
          "vue-router"
        ],
        dirs: [
          "src/hooks/**",
          "src/stores/**",
          "src/utils/**"
        ],
        resolvers: command === "build" ? [ElementPlusResolver()] : [],
        dts: "src/auto-import/imports.d.ts",
        eslintrc: {
          enabled: false
        }
      }),
      // 自动引入组件
      Components({
        dirs: [
          "src/components"
        ],
        resolvers: command === "build" ? [ElementPlusResolver()] : [],
        dts: "src/auto-import/components.d.ts"
      }),
      // 对大于 1k 的文件进行压缩
      viteCompression({
        threshold: 1e3
      })
    ].concat(
      // eslint
      command !== "build" ? [eslintPlugin({ include: ["src/**/*.js", "src/**/*.vue", "src/*.js", "src/*.vue"] })] : []
    ),
    server: {
      host: true,
      port: 9527,
      open: true
    },
    resolve: {
      alias: {
        "@": path.resolve(__vite_injected_original_dirname, "src"),
        "vue-i18n": "vue-i18n/dist/vue-i18n.cjs.js"
      }
    },
    build: {
      base: "./",
      rollupOptions: {
        // 静态资源分类打包
        output: {
          chunkFileNames: "static/js/[name]-[hash].js",
          entryFileNames: "static/js/[name]-[hash].js",
          assetFileNames: "static/[ext]/[name]-[hash].[ext]",
          // 静态资源分拆打包
          manualChunks(id) {
            if (id.includes("node_modules")) {
              if (id.toString().indexOf(".pnpm/") !== -1) {
                return id.toString().split(".pnpm/")[1].split("/")[0].toString();
              } else if (id.toString().indexOf("node_modules/") !== -1) {
                return id.toString().split("node_modules/")[1].split("/")[0].toString();
              }
            }
          }
        }
      },
      sourcemap: false,
      target: "es2015",
      reportCompressedSize: false
    }
  };
});
export {
  vite_config_default as default
};
//# sourceMappingURL=data:application/json;base64,ewogICJ2ZXJzaW9uIjogMywKICAic291cmNlcyI6IFsidml0ZS5jb25maWcuanMiXSwKICAic291cmNlc0NvbnRlbnQiOiBbImNvbnN0IF9fdml0ZV9pbmplY3RlZF9vcmlnaW5hbF9kaXJuYW1lID0gXCJDOlxcXFxVc2Vyc1xcXFxcdTlFQzRcXFxcRGVza3RvcFxcXFxtYWxsXFxcXG1hbGw0di1tYXN0ZXJcXFxcbWFsbDR2LW1hc3RlclwiO2NvbnN0IF9fdml0ZV9pbmplY3RlZF9vcmlnaW5hbF9maWxlbmFtZSA9IFwiQzpcXFxcVXNlcnNcXFxcXHU5RUM0XFxcXERlc2t0b3BcXFxcbWFsbFxcXFxtYWxsNHYtbWFzdGVyXFxcXG1hbGw0di1tYXN0ZXJcXFxcdml0ZS5jb25maWcuanNcIjtjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfaW1wb3J0X21ldGFfdXJsID0gXCJmaWxlOi8vL0M6L1VzZXJzLyVFOSVCQiU4NC9EZXNrdG9wL21hbGwvbWFsbDR2LW1hc3Rlci9tYWxsNHYtbWFzdGVyL3ZpdGUuY29uZmlnLmpzXCI7aW1wb3J0IHsgZGVmaW5lQ29uZmlnLCBsb2FkRW52IH0gZnJvbSAndml0ZSdcbmltcG9ydCB2dWUgZnJvbSAnQHZpdGVqcy9wbHVnaW4tdnVlJ1xuaW1wb3J0IHBhdGggZnJvbSAncGF0aCdcbmltcG9ydCBBdXRvSW1wb3J0IGZyb20gJ3VucGx1Z2luLWF1dG8taW1wb3J0L3ZpdGUnXG5pbXBvcnQgQ29tcG9uZW50cyBmcm9tICd1bnBsdWdpbi12dWUtY29tcG9uZW50cy92aXRlJ1xuaW1wb3J0IHsgRWxlbWVudFBsdXNSZXNvbHZlciB9IGZyb20gJ3VucGx1Z2luLXZ1ZS1jb21wb25lbnRzL3Jlc29sdmVycydcbmltcG9ydCB7IGNyZWF0ZVN2Z0ljb25zUGx1Z2luIH0gZnJvbSAndml0ZS1wbHVnaW4tc3ZnLWljb25zJ1xuaW1wb3J0IHZpdGVDb21wcmVzc2lvbiBmcm9tICd2aXRlLXBsdWdpbi1jb21wcmVzc2lvbidcblxuLy8gZXNsaW50XG5pbXBvcnQgZXNsaW50UGx1Z2luIGZyb20gJ3ZpdGUtcGx1Z2luLWVzbGludCdcblxuLy8gaHR0cHM6Ly92aXRlanMuZGV2L2NvbmZpZy9cbmV4cG9ydCBkZWZhdWx0IGRlZmluZUNvbmZpZygoeyBjb21tYW5kIH0pPT4ge1xuICByZXR1cm4ge1xuICAgIHBsdWdpbnM6IFtcbiAgICAgIHZ1ZSgpLFxuICAgICAgY3JlYXRlU3ZnSWNvbnNQbHVnaW4oe1xuICAgICAgICBpY29uRGlyczogW3BhdGgucmVzb2x2ZShwcm9jZXNzLmN3ZCgpLCAnc3JjL2ljb25zL3N2ZycpXSxcbiAgICAgICAgc3ltYm9sSWQ6ICdpY29uLVtkaXJdLVtuYW1lXSdcbiAgICAgIH0pLFxuICAgICAgLy8gXHU4MUVBXHU1MkE4XHU1RjE1XHU1MTY1XHU1MTg1XHU1QkI5XG4gICAgICBBdXRvSW1wb3J0KHtcbiAgICAgICAgaW1wb3J0czogW1xuICAgICAgICAgICd2dWUnLFxuICAgICAgICAgICd2dWUtcm91dGVyJ1xuICAgICAgICBdLFxuICAgICAgICBkaXJzOiBbXG4gICAgICAgICAgJ3NyYy9ob29rcy8qKicsXG4gICAgICAgICAgJ3NyYy9zdG9yZXMvKionLFxuICAgICAgICAgICdzcmMvdXRpbHMvKionXG4gICAgICAgIF0sXG4gICAgICAgIHJlc29sdmVyczogY29tbWFuZCA9PT0gJ2J1aWxkJyA/IFtFbGVtZW50UGx1c1Jlc29sdmVyKCldIDogW10sXG4gICAgICAgIGR0czogJ3NyYy9hdXRvLWltcG9ydC9pbXBvcnRzLmQudHMnLFxuICAgICAgICBlc2xpbnRyYzoge1xuICAgICAgICAgIGVuYWJsZWQ6IGZhbHNlXG4gICAgICAgIH1cbiAgICAgIH0pLFxuICAgICAgLy8gXHU4MUVBXHU1MkE4XHU1RjE1XHU1MTY1XHU3RUM0XHU0RUY2XG4gICAgICBDb21wb25lbnRzKHtcbiAgICAgICAgZGlyczogW1xuICAgICAgICAgICdzcmMvY29tcG9uZW50cydcbiAgICAgICAgXSxcbiAgICAgICAgcmVzb2x2ZXJzOiBjb21tYW5kID09PSAnYnVpbGQnID8gW0VsZW1lbnRQbHVzUmVzb2x2ZXIoKV0gOiBbXSxcbiAgICAgICAgZHRzOiAnc3JjL2F1dG8taW1wb3J0L2NvbXBvbmVudHMuZC50cydcbiAgICAgIH0pLFxuICAgICAgLy8gXHU1QkY5XHU1OTI3XHU0RThFIDFrIFx1NzY4NFx1NjU4N1x1NEVGNlx1OEZEQlx1ODg0Q1x1NTM4Qlx1N0YyOVxuICAgICAgdml0ZUNvbXByZXNzaW9uKHtcbiAgICAgICAgdGhyZXNob2xkOiAxMDAwLFxuICAgICAgfSlcbiAgICBdLmNvbmNhdChcbiAgICAgIC8vIGVzbGludFxuICAgICAgY29tbWFuZCAhPT0gJ2J1aWxkJyA/IFtlc2xpbnRQbHVnaW4oeyBpbmNsdWRlOiBbJ3NyYy8qKi8qLmpzJywgJ3NyYy8qKi8qLnZ1ZScsICdzcmMvKi5qcycsICdzcmMvKi52dWUnXSB9KV0gOiBbXVxuICAgICksXG4gICAgc2VydmVyOiB7XG4gICAgICBob3N0OiB0cnVlLFxuICAgICAgcG9ydDogOTUyNyxcbiAgICAgIG9wZW46IHRydWVcbiAgICB9LFxuICAgIHJlc29sdmU6IHtcbiAgICAgIGFsaWFzOiB7XG4gICAgICAgICdAJzogcGF0aC5yZXNvbHZlKF9fZGlybmFtZSwgJ3NyYycpLFxuICAgICAgICAndnVlLWkxOG4nOiAndnVlLWkxOG4vZGlzdC92dWUtaTE4bi5janMuanMnXG4gICAgICB9XG4gICAgfSxcbiAgICBidWlsZDoge1xuICAgICAgYmFzZTogJy4vJyxcbiAgICAgIHJvbGx1cE9wdGlvbnM6IHtcbiAgICAgICAgLy8gXHU5NzU5XHU2MDAxXHU4RDQ0XHU2RTkwXHU1MjA2XHU3QzdCXHU2MjUzXHU1MzA1XG4gICAgICAgIG91dHB1dDoge1xuICAgICAgICAgIGNodW5rRmlsZU5hbWVzOiAnc3RhdGljL2pzL1tuYW1lXS1baGFzaF0uanMnLFxuICAgICAgICAgIGVudHJ5RmlsZU5hbWVzOiAnc3RhdGljL2pzL1tuYW1lXS1baGFzaF0uanMnLFxuICAgICAgICAgIGFzc2V0RmlsZU5hbWVzOiAnc3RhdGljL1tleHRdL1tuYW1lXS1baGFzaF0uW2V4dF0nLFxuICAgICAgICAgIC8vIFx1OTc1OVx1NjAwMVx1OEQ0NFx1NkU5MFx1NTIwNlx1NjJDNlx1NjI1M1x1NTMwNVxuICAgICAgICAgIG1hbnVhbENodW5rcyAoaWQpIHtcbiAgICAgICAgICAgIGlmIChpZC5pbmNsdWRlcygnbm9kZV9tb2R1bGVzJykpIHtcbiAgICAgICAgICAgICAgaWYgKGlkLnRvU3RyaW5nKCkuaW5kZXhPZignLnBucG0vJykgIT09IC0xKSB7XG4gICAgICAgICAgICAgICAgcmV0dXJuIGlkLnRvU3RyaW5nKCkuc3BsaXQoJy5wbnBtLycpWzFdLnNwbGl0KCcvJylbMF0udG9TdHJpbmcoKTtcbiAgICAgICAgICAgICAgfSBlbHNlIGlmIChpZC50b1N0cmluZygpLmluZGV4T2YoJ25vZGVfbW9kdWxlcy8nKSAhPT0gLTEpIHtcbiAgICAgICAgICAgICAgICByZXR1cm4gaWQudG9TdHJpbmcoKS5zcGxpdCgnbm9kZV9tb2R1bGVzLycpWzFdLnNwbGl0KCcvJylbMF0udG9TdHJpbmcoKTtcbiAgICAgICAgICAgICAgfVxuICAgICAgICAgICAgfVxuICAgICAgICAgIH1cbiAgICAgICAgfVxuICAgICAgfSxcbiAgICAgIHNvdXJjZW1hcDogZmFsc2UsXG4gICAgICB0YXJnZXQ6ICdlczIwMTUnLFxuICAgICAgcmVwb3J0Q29tcHJlc3NlZFNpemU6IGZhbHNlXG4gICAgfVxuICB9XG59KVxuIl0sCiAgIm1hcHBpbmdzIjogIjtBQUFpVyxTQUFTLGNBQWMsZUFBZTtBQUN2WSxPQUFPLFNBQVM7QUFDaEIsT0FBTyxVQUFVO0FBQ2pCLE9BQU8sZ0JBQWdCO0FBQ3ZCLE9BQU8sZ0JBQWdCO0FBQ3ZCLFNBQVMsMkJBQTJCO0FBQ3BDLFNBQVMsNEJBQTRCO0FBQ3JDLE9BQU8scUJBQXFCO0FBRzVCLE9BQU8sa0JBQWtCO0FBVnpCLElBQU0sbUNBQW1DO0FBYXpDLElBQU8sc0JBQVEsYUFBYSxDQUFDLEVBQUUsUUFBUSxNQUFLO0FBQzFDLFNBQU87QUFBQSxJQUNMLFNBQVM7QUFBQSxNQUNQLElBQUk7QUFBQSxNQUNKLHFCQUFxQjtBQUFBLFFBQ25CLFVBQVUsQ0FBQyxLQUFLLFFBQVEsUUFBUSxJQUFJLEdBQUcsZUFBZSxDQUFDO0FBQUEsUUFDdkQsVUFBVTtBQUFBLE1BQ1osQ0FBQztBQUFBO0FBQUEsTUFFRCxXQUFXO0FBQUEsUUFDVCxTQUFTO0FBQUEsVUFDUDtBQUFBLFVBQ0E7QUFBQSxRQUNGO0FBQUEsUUFDQSxNQUFNO0FBQUEsVUFDSjtBQUFBLFVBQ0E7QUFBQSxVQUNBO0FBQUEsUUFDRjtBQUFBLFFBQ0EsV0FBVyxZQUFZLFVBQVUsQ0FBQyxvQkFBb0IsQ0FBQyxJQUFJLENBQUM7QUFBQSxRQUM1RCxLQUFLO0FBQUEsUUFDTCxVQUFVO0FBQUEsVUFDUixTQUFTO0FBQUEsUUFDWDtBQUFBLE1BQ0YsQ0FBQztBQUFBO0FBQUEsTUFFRCxXQUFXO0FBQUEsUUFDVCxNQUFNO0FBQUEsVUFDSjtBQUFBLFFBQ0Y7QUFBQSxRQUNBLFdBQVcsWUFBWSxVQUFVLENBQUMsb0JBQW9CLENBQUMsSUFBSSxDQUFDO0FBQUEsUUFDNUQsS0FBSztBQUFBLE1BQ1AsQ0FBQztBQUFBO0FBQUEsTUFFRCxnQkFBZ0I7QUFBQSxRQUNkLFdBQVc7QUFBQSxNQUNiLENBQUM7QUFBQSxJQUNILEVBQUU7QUFBQTtBQUFBLE1BRUEsWUFBWSxVQUFVLENBQUMsYUFBYSxFQUFFLFNBQVMsQ0FBQyxlQUFlLGdCQUFnQixZQUFZLFdBQVcsRUFBRSxDQUFDLENBQUMsSUFBSSxDQUFDO0FBQUEsSUFDakg7QUFBQSxJQUNBLFFBQVE7QUFBQSxNQUNOLE1BQU07QUFBQSxNQUNOLE1BQU07QUFBQSxNQUNOLE1BQU07QUFBQSxJQUNSO0FBQUEsSUFDQSxTQUFTO0FBQUEsTUFDUCxPQUFPO0FBQUEsUUFDTCxLQUFLLEtBQUssUUFBUSxrQ0FBVyxLQUFLO0FBQUEsUUFDbEMsWUFBWTtBQUFBLE1BQ2Q7QUFBQSxJQUNGO0FBQUEsSUFDQSxPQUFPO0FBQUEsTUFDTCxNQUFNO0FBQUEsTUFDTixlQUFlO0FBQUE7QUFBQSxRQUViLFFBQVE7QUFBQSxVQUNOLGdCQUFnQjtBQUFBLFVBQ2hCLGdCQUFnQjtBQUFBLFVBQ2hCLGdCQUFnQjtBQUFBO0FBQUEsVUFFaEIsYUFBYyxJQUFJO0FBQ2hCLGdCQUFJLEdBQUcsU0FBUyxjQUFjLEdBQUc7QUFDL0Isa0JBQUksR0FBRyxTQUFTLEVBQUUsUUFBUSxRQUFRLE1BQU0sSUFBSTtBQUMxQyx1QkFBTyxHQUFHLFNBQVMsRUFBRSxNQUFNLFFBQVEsRUFBRSxDQUFDLEVBQUUsTUFBTSxHQUFHLEVBQUUsQ0FBQyxFQUFFLFNBQVM7QUFBQSxjQUNqRSxXQUFXLEdBQUcsU0FBUyxFQUFFLFFBQVEsZUFBZSxNQUFNLElBQUk7QUFDeEQsdUJBQU8sR0FBRyxTQUFTLEVBQUUsTUFBTSxlQUFlLEVBQUUsQ0FBQyxFQUFFLE1BQU0sR0FBRyxFQUFFLENBQUMsRUFBRSxTQUFTO0FBQUEsY0FDeEU7QUFBQSxZQUNGO0FBQUEsVUFDRjtBQUFBLFFBQ0Y7QUFBQSxNQUNGO0FBQUEsTUFDQSxXQUFXO0FBQUEsTUFDWCxRQUFRO0FBQUEsTUFDUixzQkFBc0I7QUFBQSxJQUN4QjtBQUFBLEVBQ0Y7QUFDRixDQUFDOyIsCiAgIm5hbWVzIjogW10KfQo=
