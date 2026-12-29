export default {
	baseUrl: 'http://localhost:8080/springboot515/',
	name: '/springboot515',
	indexNav: [
		{
			name: '摄影套餐',
			url: '/index/sheyingtaocan',
		},
		{
			name: '作品集',
			url: '/index/zuopinji',
		},
		{
			name: '公告信息',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '公告信息',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
