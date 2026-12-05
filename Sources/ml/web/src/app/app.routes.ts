import type { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    title: 'ML',
    loadComponent: () => import('./home/home.page').then((module) => module.Home),
  },
  {
    path: 'recommendation',
    title: '推荐 · ML',
    loadComponent: () =>
      import('./recommendation/recommendation.page').then((module) => module.RecommendationPage),
  },
  {
    path: 'vision',
    title: '视觉 · ML',
    loadComponent: () => import('./vision/vision.page').then((module) => module.VisionPage),
  },
  {
    path: 'rag',
    title: 'RAG · ML',
    loadComponent: () => import('./rag/rag.page').then((module) => module.RagPage),
  },
  {
    path: 'image',
    title: '图像生成 · ML',
    loadComponent: () => import('./image/image.page').then((module) => module.ImagePage),
  },
  {
    path: 'speech',
    title: '语音 · ML',
    loadComponent: () => import('./speech/speech.page').then((module) => module.SpeechPage),
  },
  {
    path: 'video',
    title: '视频生成 · ML',
    loadComponent: () => import('./video/video.page').then((module) => module.VideoPage),
  },
  { path: '**', redirectTo: '' },
];
