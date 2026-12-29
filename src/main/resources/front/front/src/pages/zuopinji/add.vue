<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
			>
			<el-form-item class="add-item" label="作品名称" prop="zuopinmingcheng">
				<el-input v-model="ruleForm.zuopinmingcheng" 
					placeholder="作品名称" clearable :disabled=" false  ||ro.zuopinmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="作品封面" v-if="type!='cross' || (type=='cross' && !ro.zuopinfengmian)" prop="zuopinfengmian">
				<file-upload
					tip="点击上传作品封面"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:fileUrls="ruleForm.zuopinfengmian?ruleForm.zuopinfengmian:''"
					@change="zuopinfengmianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="作品封面" prop="zuopinfengmian">
				<img v-if="ruleForm.zuopinfengmian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.zuopinfengmian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.zuopinfengmian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="照片相册" prop="zhaopianxiangce">
				<file-upload
					tip="点击上传照片相册"
					action="file/upload"
					:limit="1"
					:type="3"
					:multiple="true"
					:fileUrls="ruleForm.zhaopianxiangce?ruleForm.zhaopianxiangce:''"
					@change="zhaopianxiangceUploadChange"
					></file-upload>
			</el-form-item>  
			<el-form-item class="add-item" label="发布时间" prop="fabushijian">
				<el-date-picker
					:disabled=" false  ||ro.fabushijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.fabushijian" 
					type="datetime"
					placeholder="发布时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="摄影师账号" prop="sheyingshizhanghao">
				<el-input v-model="ruleForm.sheyingshizhanghao" 
					placeholder="摄影师账号" clearable :disabled=" false  ||ro.sheyingshizhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影师姓名" prop="sheyingshixingming">
				<el-input v-model="ruleForm.sheyingshixingming" 
					placeholder="摄影师姓名" clearable :disabled=" false  ||ro.sheyingshixingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影师级别" prop="sheyingshijibie">
				<el-input v-model="ruleForm.sheyingshijibie" 
					placeholder="摄影师级别" clearable :disabled=" false  ||ro.sheyingshijibie"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户账号" prop="yonghuzhanghao">
				<el-input v-model="ruleForm.yonghuzhanghao" 
					placeholder="用户账号" clearable :disabled=" false  ||ro.yonghuzhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户姓名" prop="yonghuxingming">
				<el-input v-model="ruleForm.yonghuxingming" 
					placeholder="用户姓名" clearable :disabled=" false  ||ro.yonghuxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户电话" prop="yonghudianhua">
				<el-input v-model="ruleForm.yonghudianhua" 
					placeholder="用户电话" clearable :disabled=" false  ||ro.yonghudianhua"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="作品介绍" prop="zuopinjieshao">
				<el-input
					type="textarea"
					:rows="8"
					placeholder="作品介绍"
					v-model="ruleForm.zuopinjieshao">
					</el-input>
			</el-form-item>
			<el-form-item class="add-item" label="制作情况" prop="zhizuoqingkuang">
				<el-input
					type="textarea"
					:rows="8"
					placeholder="制作情况"
					v-model="ruleForm.zhizuoqingkuang">
					</el-input>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont "></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont "></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					zuopinmingcheng : false,
					zuopinfengmian : false,
					zuopinjieshao : false,
					zhaopianxiangce : false,
					zhizuoqingkuang : false,
					fabushijian : false,
					sheyingshizhanghao : false,
					sheyingshixingming : false,
					sheyingshijibie : false,
					yonghuzhanghao : false,
					yonghuxingming : false,
					yonghudianhua : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					zuopinmingcheng: '',
					zuopinfengmian: '',
					zuopinjieshao: '',
					zhaopianxiangce: '',
					zhizuoqingkuang: '',
					fabushijian: '',
					sheyingshizhanghao: '',
					sheyingshixingming: '',
					sheyingshijibie: '',
					yonghuzhanghao: '',
					yonghuxingming: '',
					yonghudianhua: '',
				},


				rules: {
					zuopinmingcheng: [
						{ required: true, message: '作品名称不能为空', trigger: 'blur' },
					],
					zuopinfengmian: [
					],
					zuopinjieshao: [
					],
					zhaopianxiangce: [
					],
					zhizuoqingkuang: [
						{ required: true, message: '制作情况不能为空', trigger: 'blur' },
					],
					fabushijian: [
					],
					sheyingshizhanghao: [
					],
					sheyingshixingming: [
					],
					sheyingshijibie: [
					],
					yonghuzhanghao: [
					],
					yonghuxingming: [
					],
					yonghudianhua: [
					],
				},
				centerType: false,
			};
		},
		computed: {



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
			this.ruleForm.fabushijian = this.getCurDateTime()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='zuopinmingcheng'){
							this.ruleForm.zuopinmingcheng = obj[o];
							this.ro.zuopinmingcheng = true;
							continue;
						}
						if(o=='zuopinfengmian'){
							this.ruleForm.zuopinfengmian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.zuopinfengmian = true;
							continue;
						}
						if(o=='zuopinjieshao'){
							this.ruleForm.zuopinjieshao = obj[o];
							this.ro.zuopinjieshao = true;
							continue;
						}
						if(o=='zhaopianxiangce'){
							this.ruleForm.zhaopianxiangce = obj[o];
							this.ro.zhaopianxiangce = true;
							continue;
						}
						if(o=='zhizuoqingkuang'){
							this.ruleForm.zhizuoqingkuang = obj[o];
							this.ro.zhizuoqingkuang = true;
							continue;
						}
						if(o=='fabushijian'){
							this.ruleForm.fabushijian = obj[o];
							this.ro.fabushijian = true;
							continue;
						}
						if(o=='sheyingshizhanghao'){
							this.ruleForm.sheyingshizhanghao = obj[o];
							this.ro.sheyingshizhanghao = true;
							continue;
						}
						if(o=='sheyingshixingming'){
							this.ruleForm.sheyingshixingming = obj[o];
							this.ro.sheyingshixingming = true;
							continue;
						}
						if(o=='sheyingshijibie'){
							this.ruleForm.sheyingshijibie = obj[o];
							this.ro.sheyingshijibie = true;
							continue;
						}
						if(o=='yonghuzhanghao'){
							this.ruleForm.yonghuzhanghao = obj[o];
							this.ro.yonghuzhanghao = true;
							continue;
						}
						if(o=='yonghuxingming'){
							this.ruleForm.yonghuxingming = obj[o];
							this.ro.yonghuxingming = true;
							continue;
						}
						if(o=='yonghudianhua'){
							this.ruleForm.yonghudianhua = obj[o];
							this.ro.yonghudianhua = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.sheyingshizhanghao!=''&&json.sheyingshizhanghao) || json.sheyingshizhanghao==0){
							this.ruleForm.sheyingshizhanghao = json.sheyingshizhanghao;
							this.ro.sheyingshizhanghao = true;
						}
						if((json.sheyingshixingming!=''&&json.sheyingshixingming) || json.sheyingshixingming==0){
							this.ruleForm.sheyingshixingming = json.sheyingshixingming;
							this.ro.sheyingshixingming = true;
						}
						if((json.sheyingshijibie!=''&&json.sheyingshijibie) || json.sheyingshijibie==0){
							this.ruleForm.sheyingshijibie = json.sheyingshijibie;
							this.ro.sheyingshijibie = true;
						}
					}
				});

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit()
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			info() {
				this.$http.get(`zuopinji/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}


						await this.$http.post(`zuopinji/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			zuopinfengmianUploadChange(fileUrls) {
				this.ruleForm.zuopinfengmian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
			zhaopianxiangceUploadChange(fileUrls) {
				this.ruleForm.zhaopianxiangce = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 0 0 20px;
		margin: 0px auto;
		color: #666;
		background: #fff;
		width: 1200px;
		font-size: 16px;
		position: relative;
		.add-update-form {
			margin: 20px 0 0;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				border-radius: 0px;
				padding: 0px 0 0;
				margin: 0 0 20px 0;
				background: #fff;
				border-color: #ddd;
				border-width:  0 0 1px;
				border-style: dashed;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #666;
					font-weight: 500;
					width: 180px;
					font-size: inherit;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 180px;
				}
				.el-input {
					width: auto;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: rgba(85, 85, 127, 1.0);
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: rgba(85, 85, 127, 1.0);
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: auto;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 10px;
					color: inherit;
					width: 100%;
					font-size: 16px;
					min-width: inherit !important;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor {
					width: auto;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload__tip {
					color: #888;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					min-height: 150px;
					min-width: 48%;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0px solid #ddd;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: auto;
					font-size: 16px;
					min-height: 150px;
					min-width: 50%;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: inherit;
					font-size: inherit;
				}
				/deep/ textarea::placeholder {
					color: inherit;
					font-size: inherit;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					min-height: 350px;
					border-color: #ccc;
					border-width: 0px;
					border-style: solid;
					height: auto;
				}
				.upload-img {
					object-fit: cover;
					width: 100px;
					height: 100px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 20px;
					margin: 0;
					color: #333;
					background: #475a8330;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 34px;
					height: 34px;
				}
				.viewBtn:hover {
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #333;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px 0;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 0px;
					padding: 0 24px 0 30px;
					margin: 0 20px 0 0;
					background: #fa710d;
					display: inline-block;
					width: auto;
					font-size: 16px;
					line-height: 44px;
					min-width: 120px;
					height: 44px;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.submitBtn:hover {
					color: #fff;
					.icon {
					}
					.text {
					}
				}
				.closeBtn {
					border: 0px solid #ddd;
					cursor: pointer;
					padding: 0 24px 0 30px;
					margin: 0 20px 0 0;
					color: #333;
					display: inline-block;
					font-size: 16px;
					line-height: 44px;
					border-radius: 0px;
					background: #e6cca6;
					width: auto;
					min-width: 120px;
					height: 44px;
					.icon {
						color: #fff;
					}
					.text {
						color: #333;
						text-align: center;
					}
				}
				.closeBtn:hover {
					color: #fff;
					.icon {
					}
					.text {
						color: #fff;
						text-align: center;
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
