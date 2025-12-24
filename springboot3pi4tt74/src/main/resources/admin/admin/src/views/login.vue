<template>
	<div>
		<div class="login-container">
			<el-form class="login_form animate__animated animate__bounceInUp">
				<div class="login_form2">
					<div class="title-container">基于springboot的扶贫助农系统及其小程序的实现</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							账号：
						</div>
						<input placeholder="请输入账号：" name="username" type="text" v-model="rulesForm.username">
					</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							密码：
						</div>
						<div class="password-box">
							<input placeholder="请输入密码：" name="password" :type="showPassword?'text':'password'" v-model="rulesForm.password">
							<span class="icon iconfont" :class="showPassword?'icon-liulan13':'icon-liulan17'" @click="showPassword=!showPassword"></span>
						</div>
					</div>

					<div class="list-item select" v-if="roles.length>1">
						<div class="lable">
							角色：
						</div>
						<el-select v-model="rulesForm.role" placeholder="请选择角色：">
							<el-option v-if="loginType==1||(loginType==2&&item.roleName!='管理员')" v-for="item in roles" :key="item.roleName" :label="item.roleName" :value="item.roleName" />
						</el-select>
					</div>

		
					<div class="login-btn">
						<div class="login-btn1">
							<el-button v-if="loginType==1" type="primary" @click="login()" class="loginInBt">登录</el-button>
						</div>
						<div class="login-btn2">
							<el-button type="primary" @click="register('nonghu')" class="register">
								注册农户							</el-button>
						</div>
						<div class="login-btn3">
						</div>
					</div>
				</div>
			</el-form>
		</div>
	</div>
</template>
<script>
	import 'animate.css'
	import menu from "@/utils/menu";
	export default {
		data() {
			return {
				verifyCheck2: false,
				flag: false,
				baseUrl:this.$base.url,
				loginType: 1,
				rulesForm: {
					username: "",
					password: "",
					role: "",
				},
				menus: [],
				roles: [],
				tableName: "",
				showPassword: false,
			};
		},
		mounted() {
			let menus = menu.list();
			this.menus = menus;

			for (let i = 0; i < this.menus.length; i++) {
				if (this.menus[i].hasBackLogin=='是') {
					this.roles.push(this.menus[i])
				}
			}

		},
		created() {

		},
		destroyed() {
		},
		components: {
		},
		methods: {

			//注册
			register(tableName){
				this.$storage.set("loginTable", tableName);
				this.$router.push({path:'/register',query:{pageFlag:'register'}})
			},
			// 登陆
			login() {

				if (!this.rulesForm.username) {
					this.$message.error("请输入用户名");
					return;
				}
				if (!this.rulesForm.password) {
					this.$message.error("请输入密码");
					return;
				}
				if(this.roles.length>1) {
					if (!this.rulesForm.role) {
						this.$message.error("请选择角色");
						return;
					}

					let menus = this.menus;
					for (let i = 0; i < menus.length; i++) {
						if (menus[i].roleName == this.rulesForm.role) {
							this.tableName = menus[i].tableName;
						}
					}
				} else {
					this.tableName = this.roles[0].tableName;
					this.rulesForm.role = this.roles[0].roleName;
				}
		
				this.loginPost()
			},
			loginPost() {
				this.$http({
					url: `${this.tableName}/login?username=${this.rulesForm.username}&password=${this.rulesForm.password}`,
					method: "post"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.$storage.set("Token", data.token);
						this.$storage.set("role", this.rulesForm.role);
						this.$storage.set("sessionTable", this.tableName);
						this.$storage.set("adminName", this.rulesForm.username);
						this.$router.replace({ path: "/" });
					} else {
						this.$message.error(data.msg);
					}
				});
			},
		}
	}
</script>

<style lang="scss" scoped>
.login-container {
	min-height: 100vh;
	position: relative;
	background-repeat: no-repeat;
	background-position: center center;
	background-size: cover;
	background: url(http://codegen.caihongy.cn/20241120/658afc76c5174c1398814dd3daee137d.jpg);
	background-repeat: no-repeat;
	background-size: 100% 100%;
	background: url(http://codegen.caihongy.cn/20241120/658afc76c5174c1398814dd3daee137d.jpg);
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-position: center bottom;

	.login_form {
		border-radius: 20px;
		padding: 0;
		margin: 0;
		z-index: 1000;
		flex-direction: column;
		background: #fff;
		display: flex;
		width: 1200px;
		align-items: center;
		position: relative;
		flex-wrap: wrap;
		height: auto;
		.login_form2 {
			border-radius: 20px;
			padding: 30px 80px 20px 660px;
			background: url(http://codegen.caihongy.cn/20241120/2c5079eff8c048848532edf866bbf796.jpg) no-repeat left center / 600px 100%;
			width: 100%;
		}
		.title-container {
			padding: 0 0px;
			margin: 0 0 20px -40px;
			color: #ce535f;
			white-space: nowrap;
			background: none;
			font-weight: 600;
			width: calc(100% + 80px);
			font-size: 18px;
			line-height: 40px;
			text-align: center;
		}
		.list-item {
			padding: 0;
			margin: 0 0 10px;
			display: flex;
			width: calc(100% - 0px);
			align-items: center;
			position: relative;
			flex-wrap: wrap;
			.lable {
				padding: 0 20px 0 0;
				color: #333;
				background: none;
				width: 100%;
				font-size: 15px;
				line-height: 44px;
				text-align: left;
			}
			input {
				border: 1px solid #b8b8b8;
				border-radius: 6px;
				padding: 0 10px;
				color: #999;
				background: #fff;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			input:focus {
				border: 1px solid #ce535f;
				border-radius: 6px;
				padding: 0 10px;
				outline: none;
				color: #999;
				background: #fff;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			.password-box {
				display: flex;
				width: 100%;
				position: relative;
				align-items: center;
				input {
					border: 1px solid #b8b8b8;
					border-radius: 6px;
					padding: 0 10px;
					color: #999;
					background: #fff;
					width: 100%;
					font-size: 14px;
					height: 44px;
				}
				input:focus {
					border: 1px solid #ce535f;
					border-radius: 6px;
					padding: 0 10px;
					outline: none;
					color: #999;
					background: #fff;
					width: 100%;
					font-size: 14px;
					height: 44px;
				}
				.iconfont {
					cursor: pointer;
					z-index: 1;
					color: #ccc;
					top: 0;
					font-size: 16px;
					line-height: 44px;
					position: absolute;
					right: 12px;
				}
			}
			input::placeholder {
				color: #999;
				font-size: 16px;
			}
			/deep/ .el-select {
				width: 100%;
			}
			/deep/ .el-select .el-input__inner {
				border: 1px solid #b8b8b8;
				border-radius: 6px;
				padding: 0 10px;
				color: #999;
				background: #fff;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			/deep/ .el-select .is-focus .el-input__inner {
				border: 1px solid #ce535f;
				border-radius: 6px;
				padding: 0 10px;
				outline: none;
				color: #999;
				background: #fff;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			/deep/ .el-select .el-input__inner::placeholder{
				color: #999;
				font-size: 16px;
			}
		}
		.login-btn {
			margin: 0;
			display: flex;
			width: calc(100% - 0px);
			justify-content: center;
			align-items: center;
			flex-wrap: wrap;
			.login-btn1 {
				margin: 0;
				width: calc(100% - 0px);
				order: 2;
			}
			.login-btn2 {
				margin: 10px 0;
				display: flex;
				width: 100%;
				justify-content: center;
				align-items: center;
				flex-wrap: wrap;
				order: 3;
			}
			.login-btn3 {
				margin: 10px 0 0;
				width: 100%;
			}
			.loginInBt {
				border: 0px solid rgba(0, 0, 0, 1);
				cursor: pointer;
				padding: 0 10px;
				margin: 0 0 10px;
				color: #fff;
				font-weight: 600;
				letter-spacing: 2px;
				font-size: 22px;
				border-radius: 50px;
				background: linear-gradient(290deg, rgba(253,206,187,1) 0%, rgba(215,92,108,1) 100%);
				width: 100%;
				min-width: 68px;
				height: 56px;
			}
			.loginInBt:hover {
				opacity: 1;
			}
			.register {
				border: 1px solid #b8b8b8;
				cursor: pointer;
				border-radius: 8px;
				padding: 0 6px;
				margin: 0 6px;
				color: #b8b8b8;
				background: none;
				width: auto;
				font-size: 16px;
				height: 32px;
			}
			.register:hover {
				opacity: 1;
			}
			.forget {
				border: 0;
				cursor: pointer;
				border-radius: 0;
				padding: 0;
				margin: 0 10px 10px 0;
				color: #ce535f;
				background: none;
				width: 100%;
				font-size: 15px;
				text-align: center;
				height: 34px;
			}
			.forget:hover {
				opacity: 1;
			}
		}
	}
}

</style>
