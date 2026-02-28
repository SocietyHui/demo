# 将本地项目与 GitHub 关联

## 一、在 GitHub 上创建仓库

1. 打开 https://github.com/new
2. 填写仓库名（如 `demo`），选 Public，**不要**勾选 “Add a README file”
3. 点击 “Create repository”

## 二、在本地关联并推送

在项目根目录 `E:\YintaWorkspace\demo` 下执行（把 `你的用户名` 和 `demo` 换成你的 GitHub 用户名和仓库名）：

```bash
git remote add origin https://github.com/你的用户名/demo.git
git branch -M main
git push -u origin main
```

若使用 SSH：

```bash
git remote add origin git@github.com:你的用户名/demo.git
git branch -M main
git push -u origin main
```

首次推送若提示登录，按提示在浏览器或命令行完成 GitHub 认证即可。

## 三、之后的“自动上传”

已为本项目添加 Cursor 规则：**当 AI 在本项目中修改代码并完成后，会自动执行 `git add`、`git commit`、`git push`**，把本次改动推送到 GitHub。

你只需完成上面“二”中的关联与首次推送，之后由 AI 改动的代码会在对话里顺带完成提交与推送。

test